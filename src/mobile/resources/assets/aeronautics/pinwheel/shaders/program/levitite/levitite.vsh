// etbw4_mobile 覆盖版（VirGL 兼容）：去掉曲面细分阶段（tessellation control/evaluation），
// 由顶点着色器直接完成投影变换，并逐顶点近似计算 ghost 参数（ghostLayerFullness/depth）。
// 保留原 vsh 的 onSublevel 逐顶点位移；仅损失逐像素噪声抖动的"果冻感"视觉特效。
// 原版语义：原 tesh 中 gl_Position = ProjMat * ModelViewMat * vec4(pos,1)，故本版在 vsh 内补上该变换。
#include veil:fog
#include veil:light
#include aeronautics:levitite_utils

layout(location = 0) in vec3 Position;
layout(location = 1) in vec4 Color;
layout(location = 2) in vec2 UV0;
layout(location = 3) in ivec2 UV2;
layout(location = 4) in vec3 Normal;

uniform sampler2D Sampler2;

uniform mat4 ModelViewMat;
uniform mat4 ProjMat;
uniform vec3 ChunkOffset;
uniform int FogShape;

uniform float SableEnableNormalLighting;
uniform float SableSkyLightScale;
uniform mat3 NormalMat;

uniform float time;
uniform int onSublevel;
uniform int layerIndex;
uniform float gravityStrength;

out float vertexDistance;
out vec4 vertexColor;
out vec2 texCoord0;
out float ghostLayerFullness;
out float ghostNoiseMagnitude;
out float depth;

void main() {

    vec3 pos = Position + ChunkOffset;
    float l = 0.0;
    if(onSublevel > 0)
    {
        vec3 localVelocity = getVelocity(pos - offset);
        l = length(localVelocity);
        localVelocity *= (1-exp(-l/materialTransitionSpeed))/(l+0.001);
        pos += localVelocity * float(onSublevel) * float(layerIndex) * 0.15;
    }

    // 原曲面细分逐像素位移的逐顶点近似：ghost 层满度（与 tesh 同公式）
    float falloff = exp(-l/materialTransitionSpeed);
    float gravityScale = 1-exp(-gravityStrength/3.0);
    ghostLayerFullness = (1-falloff*falloff) * gravityScale;
    // 噪声抖动幅度置 0（fsh 中 exp(0)=1，等效关闭 layer0 的轻微去饱和近似）
    ghostNoiseMagnitude = 0.0;

    gl_Position = ProjMat * ModelViewMat * vec4(pos, 1.0);
    //slight offset towards the camera to avoid z-fighting with the stationary fallback blocks
    gl_Position.z-=0.00001;
    depth = gl_Position.z;

    vertexDistance = fog_distance(pos, FogShape);
    vertexColor = Color * minecraft_sample_lightmap(Sampler2, ivec2(UV2 * vec2(1.0, SableSkyLightScale)));
    vertexColor.rgb *= mix(vec3(1.0), vec3(block_brightness(inverse(NormalMat) * (ModelViewMat * vec4(Normal, 0.0)).xyz)), SableEnableNormalLighting);

    texCoord0 = UV0;
}
