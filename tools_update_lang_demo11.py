#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""把 lang 文件中的 planet.etbw4_core.ferronis.* 三键更名为 orsonlis.*，
并按 demo11 设定重写 name / desc；同步扩充寒涡星 cryora.desc
（18 倍大气压 / 恒星淡化 26% / 视野缩小 12% + 冰雹再 20%）。"""
import json, os, io

LANG = os.path.join(
    os.path.dirname(os.path.abspath(__file__)),
    "src/main/resources/assets/etbw4_core/lang")

# ---- 奥森利斯 Orsonlis：name（中文用「奥森利斯」，其余 8 语统一直译 Orsonlis）----
NAMES = {
    "zh_cn": "奥森利斯",
    "zh_tw": "奧森利斯",
    "lzh":   "奧森利斯",
}
DEFAULT_NAME = "Orsonlis"

# ---- 奥森利斯 desc：统一为「公转周期 = 昼夜循环 × 1.34」----
DESCS = {
 "en_us": "Saleia's colossal artificial 'tech-metal' moon (Orsonlis): 83,000 km in radius, 627,040 km above the surface, 95 Earth masses (~0.56G), tidally locked; its orbital period is 1.34x Saleia's day-night cycle, i.e. 34% slower than a full day. The surface is pure iron block and lifeless. An optional branch world; from Orsonlis the sky is dominated by Saleia itself and its ice-crystal ring.",
 "ja_jp": "サレイア星の巨大な『科技金属』人工衛星（Orsonlis）：半径83,000km、地表から627,040km、質量95地球分（約0.56G）、潮汐固定。公転周期はサレイアの昼夜サイクルの1.34倍、つまり一昼夜より34%遅い。地表は純鉄のブロック、生命なし。任意の寄り道先。Orsonlisの空には巨大なサレイア星と氷晶の環が懸かる。",
 "ko_kr": "살레이아성의 거대한 '기술 금속' 인공위성(Orsonlis): 반지름 83,000km, 표면에서 627,040km, 질량 95 지구질량(약 0.56G), 조석 고정. 공전 주기는 살레이아 낮밤 주기의 1.34배, 즉 하루보다 34% 느리다. 표면은 순철 블록, 무생물. 선택형 분기 행성; Orsonlis의 하늘에는 거대한 살레이아성과 얼음 결정 고리가 떠 있다.",
 "zh_cn": "萨莱娅星的巨型「科技金属」人造卫星（奥森利斯 Orsonlis）：半径 83,000 km，距地表 627,040 km，质量 95 M⊕（约 0.56G），潮汐锁定，公转周期为萨莱娅昼夜循环的 1.34 倍（即比一昼夜慢 34%）。地表为纯铁块，无生命。非必须前往的分支星球；其天空中悬挂着巨大的萨莱娅星与冰晶星环。",
 "zh_tw": "薩萊婭星的巨型「科技金屬」人造衛星（奧森利斯 Orsonlis）：半徑 83,000 km，距地表 627,040 km，質量 95 M⊕（約 0.56G），潮汐鎖定，公轉週期為薩萊婭晝夜循環的 1.34 倍（即比一晝夜慢 34%）。地表為純鐵塊，無生命。非必須前往的分支星球；其天空中懸掛著巨大的薩萊婭星與冰晶星環。",
 "lzh":   "薩萊婭星之巨型「科技金屬」人造衛星（奧森利斯 Orsonlis）：半徑八萬三千公里，距地表六十二萬七千又四十公里，質量九十五地（約零點五六G），潮汐所定，公轉週期乃晝夜循環之一·三四倍（遲於一晝夜者什三四）。地表皆鐵塊，無生命。可選之支線；其天空懸巨大薩萊婭星與冰晶之環。",
 "ms_my": "Bulan buatan 'logam teknologi' gergasi Saleia (Orsonlis): jejari 83,000 km, 627,040 km dari permukaan, 95 jisim Bumi (~0.56G), berkunci pasang surit; tempoh orbitnya 1.34 kali kitaran siang-malam Saleia, iaitu 34% lebih perlahan daripada satu hari. Permukaannya blok besi tulen dan tanpa nyawa. Dunia cabangan pilihan; dari Orsonlis langit dikuasai Saleia sendiri dan gelang hablur aisnya.",
 "nl_nl": "Saleia's kolossale kunstmatige 'techno-metalen' maan (Orsonlis): 83.000 km straal, 627.040 km boven het oppervlak, 95 aardmassa's (~0,56G), getijvergrendeld; zijn omlooptijd is 1,34 maal de dag-nachtcyclus van Saleia, dus 34% langzamer dan een volledige dag. Het oppervlak is massief ijzer en levenloos. Een optionele zijwereld; vanaf Orsonlis wordt de hemel gedomineerd door Saleia zelf en zijn ijskristallen ring.",
 "el_gr": "Ο τεράστιος τεχνητός «τεχνομεταλλικός» δορυφόρος της Σαλείας (Orsonlis): ακτίνα 83.000 km, 627.040 km πάνω από την επιφάνεια, 95 γήινες μάζες (~0,56G), παλιρροιακά κλειδωμένος· η περίοδος τροχιάς του είναι 1,34 φορές τον κύκλο ημέρας-νύχτας της Σαλείας, δηλαδή 34% πιο αργή από μια πλήρη ημέρα. Η επιφάνεια είναι συμπαγές σίδηρο και άνυδρη ζωής. Προαιρετικός παράπλευρος κόσμος· από το Orsonlis ο ουρανός κυριαρχείται από τη Σαλεία και τον δακτύλιό της από κρυστάλλους πάγου.",
 "th_th": "ดาวเทียมเทียมโลหะขนาดยักษ์ของซาเลยา (Orsonlis): รัศมี 83,000 กม. ห่างจากพื้นผิว 627,040 กม. มวล 95 เท่าของโลก (~0.56G) ล็อกด้วยแรงไทดัล วงโคจรใช้เวลา 1.34 เท่าของวัฏจักรวัน-คืนของซาเลยา ช้ากว่าวันเต็ม 34% พื้นผิวเป็นเหล็กบล็อกบริสุทธิ์ และไม่มีชีวิต เป็นโลกแยกทางเลือก ไม่จำเป็นต้องไป บนท้องฟ้าแห่ง Orsonlis มีซาเลยาขนาดยักษ์พร้อมวงแหวนผลึกน้ำแข็ง",
 "bo":    "ས་ལེ་ཡའི་ལྕགས་རིགས་རེབ་མོ་རྫས། (Orsonlis) ཚངས་ཤུགས་ 83,000 ཁི་ལོ་མི་ཊར། ས་ཁྲེད་ནས་ 627,040 ཁི་ལོ་མི་ཊར། གདོས་ཚད་ 95 ས། (0.56G) འཁྱགས་འཁྱིལ་གྱིས་བཀག་འགེབས། འཁོར་འཁྱིལ་གྱི་དུས་ཡུན་ནི་ཉིན་མཚན་གྱི་འཁོར་ལོའི་ 1.34 ཡིན། ས་ཁྲེད་ལྕགས་བླང་ཞིང་སྲོག་ཆ་མེད། གདམ་གསེས་ཀྱི་ལམ་ཆུང་ཡིན། Orsonlis ཀྱི་ནམ་མཁའ་ལ་ས་ལེ་ཡ་ཆེན་མོ་དང་འཁྱགས་རྫས་ཀྱི་འཁོར་ལོ་མངོན།",
}

# ---- 寒涡星 cryora.desc：补 18 倍大气压 / 恒星淡化 26% / 视野 -12%（冰雹再 -20%）----
CRYORA = {
 "en_us": "A polar world at -220C under 18x Earth's atmospheric pressure; the dense air dims the star by 26% and forcibly narrows your field of view by 12% -- another 20% during ice-crystal storms, which also yield the cooling medium.",
 "ja_jp": "極寒の世界（-220℃）、気圧は地球の18倍。濃い大気が恒星を26%淡くし、視野は12%強制的に狭まり、氷雹の間はさらに20%狭くなる。氷雹雨の間は氷晶を冷却材として採集できる。",
 "ko_kr": "극한의 세계(-220°C), 기압은 지구의 18배. 빽빽한 대기가 항성을 26% 희미하게 하고 시야를 12% 강제로 좁히며, 우박 기간에는 20% 더 좁힌다. 우박 비 동안 얼음 결정을 냉각재로 채집할 수 있다.",
 "zh_cn": "极寒世界（-220°C），大气压为地球的 18 倍；浓厚大气将恒星淡化 26%，视野被强制压缩 12%，冰雹期间再压缩 20%。冰雹雨期间可采集冰晶作为冷却介质。",
 "zh_tw": "極寒世界（-220°C），大氣壓為地球的 18 倍；濃厚大氣將恆星淡化 26%，視野被強制壓縮 12%，冰雹期間再壓縮 20%。冰雹雨期間可採集冰晶作為冷卻介質。",
 "lzh":   "极寒之界（-220°C），气压乃地之十八倍；浓浊之气掩恒星之明者什二六，视野强蹙什一又二，雹期复蹙什二。雹雨之时可采冰晶以为冷媒。",
 "ms_my": "Dunia kutub pada -220C dengan tekanan atmosfera 18 kali ganda Bumi; udara pekat memudarkan bintang sebanyak 26% dan memangkas penglihatan anda 12% — tambah 20% lagi semasa ribut hablur ais, yang juga menghasilkan bahan pendingin.",
 "nl_nl": "Een poollandschap op -220C met 18 keer de luchtdruk van de aarde; de dichte lucht dempt de ster met 26% en vernauwt je gezichtsveld met 12% — nog eens 20% tijdens ijskristallenstormen, die ook het koelmiddel opleveren.",
 "el_gr": "Μια πολική κόσμος στους -220°C με ατμοσφαιρική πίεση 18 φορές της γης· ο πυκνός αέρας αμυδραίνει τον άστρο κατά 26% και στενεύει υποχρεωτικά το οπτικό πεδίο κατά 12% — άλλα 20% κατά τις καταιγίδες με κρυστάλλους πάγου, από όπου συλλέγεται και το ψυκτικό μέσο.",
 "th_th": "โลกขั้วอุณหภูมิ -220°C แรงดันอากาศ 18 เท่าของโลก อากาศหนาทำให้ดาวสุกลดความสว่าง 26% และบีบมุมมองให้แคบลง 12% ระหว่างพายุลูกเห็บแคบลงอีก 20% ในช่วงพายุลูกเห็บยังสามารถเก็บผลึกน้ำแข็งเป็นตัวทำความเย็นได้",
 "bo":    "འཁྱགས་རོམས་ཀྱི་འཇིག་རྟེན་ཏེ་-220C ཡིན། གནམ་གྱི་གཟུགས་ཤུགས་ནི་སའི་གོང་མའི་ 18 ཡིན། གནམ་གྱི་སེར་པོས་སྐར་མའི་འོད་ 26% ལས་འགེབས། མཐོང་ཚད་ 12% ལས་བཙིར། མེ་ཤུགས་ཀྱི་སེར་པོའི་དུས་ 20% ལས་འགེབས། དུས་དེར་བསིལ་སྐྱེད་རྒྱུ་ལོ་བསྐོར་ནས་ཡོད།",
}

OLD_PREFIX = "planet.etbw4_core.ferronis."
NEW_PREFIX = "planet.etbw4_core.orsonlis."

def rebuild(data, code):
    out = {}
    for k, v in data.items():
        if k == OLD_PREFIX + "name":
            out[NEW_PREFIX + "name"] = NAMES.get(code, DEFAULT_NAME)
        elif k == OLD_PREFIX + "desc":
            out[NEW_PREFIX + "desc"] = DESCS[code]
        elif k == OLD_PREFIX + "distance":
            out[NEW_PREFIX + "distance"] = v          # 距离沿用原值
        elif k == "planet.etbw4_core.cryora.desc":
            out[k] = CRYORA[code]
        else:
            out[k] = v
    return out

changed = []
for fn in sorted(os.listdir(LANG)):
    if not fn.endswith(".json"):
        continue
    code = fn[:-5]
    path = os.path.join(LANG, fn)
    with io.open(path, encoding="utf-8") as f:
        raw = f.read()
    data = json.loads(raw)
    new = rebuild(data, code)
    assert (OLD_PREFIX + "name") in data, fn
    assert not any(k.startswith(OLD_PREFIX) for k in new), fn
    text = json.dumps(new, ensure_ascii=False, indent=2)
    if raw.endswith("\n") and not text.endswith("\n"):
        text += "\n"
    if text != raw:
        with io.open(path, "w", encoding="utf-8") as f:
            f.write(text)
        changed.append(fn)

print("updated:", " ".join(changed))
