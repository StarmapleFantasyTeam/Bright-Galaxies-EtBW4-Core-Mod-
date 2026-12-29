#version 150

uniform sampler2D DiffuseSampler;

in vec2 texCoord;

uniform vec3 Grade;
uniform float Saturation;

out vec4 fragColor;

void main() {
    vec4 inTexel = texture(DiffuseSampler, texCoord);
    float gray = dot(inTexel.rgb, vec3(0.299, 0.587, 0.114));
    vec3 graded = mix(vec3(gray), inTexel.rgb, Saturation) * Grade;
    fragColor = vec4(graded, inTexel.a);
}
