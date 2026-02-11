package defpackage;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nnn implements nnw {
    public static final /* synthetic */ int a = 0;
    private static final int[] b = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    private static final nnm c = new nnm(new nnl() { // from class: nnj
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.nnl
        public final Constructor a() {
            int i = nnn.a;
            if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(nnr.class).getConstructor(Integer.TYPE);
            }
            return null;
        }
    });
    private static final nnm d = new nnm(new nnl() { // from class: nnk
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.nnl
        public final Constructor a() {
            int i = nnn.a;
            return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(nnr.class).getConstructor(null);
        }
    });
    private ekgb e;
    private int h;
    private nvl g = new nuw();
    private boolean f = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(int i, List list) {
        switch (i) {
            case 0:
                list.add(new nxw());
                break;
            case 1:
                list.add(new nxy());
                break;
            case 2:
                list.add(new nya(null));
                break;
            case 3:
                list.add(new npe(null));
                break;
            case 4:
                nnr nnrVarA = c.a(0);
                if (nnrVarA == null) {
                    list.add(new npu(null));
                    break;
                } else {
                    list.add(nnrVarA);
                    break;
                }
            case 5:
                list.add(new npw());
                break;
            case 6:
                list.add(new nsg(new nsd(), true != this.f ? 2 : 0, this.g));
                break;
            case 7:
                list.add(new nsm(null));
                break;
            case 8:
                nvl nvlVar = this.g;
                int i2 = true != this.f ? 32 : 0;
                int i3 = ekgb.d;
                list.add(new ntj(nvlVar, i2, ekoe.a));
                list.add(new ntp(this.g, true != this.f ? 16 : 0));
                break;
            case 9:
                list.add(new nuf());
                break;
            case 10:
                list.add(new nzd());
                break;
            case 11:
                if (this.e == null) {
                    int i4 = ekgb.d;
                    this.e = ekoe.a;
                }
                list.add(new nzn(!this.f ? 1 : 0, this.g, new mfy(0L), new nyc(this.e)));
                break;
            case 12:
                list.add(new nzy());
                break;
            case 14:
                list.add(new nqc(this.h));
                break;
            case 15:
                nnr nnrVarA2 = d.a(new Object[0]);
                if (nnrVarA2 != null) {
                    list.add(nnrVarA2);
                    break;
                }
                break;
            case 16:
                list.add(new npi(!this.f ? 1 : 0, this.g));
                break;
            case 17:
                list.add(new nup());
                break;
            case 18:
                list.add(new oad());
                break;
            case 19:
                list.add(new npq());
                break;
            case 20:
                list.add(new nqb());
                break;
            case 21:
                list.add(new npp());
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01fb A[Catch: all -> 0x03e5, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0017, B:9:0x001e, B:138:0x01fb, B:139:0x01fe, B:259:0x03c3, B:260:0x03c6, B:262:0x03cb, B:265:0x03d1, B:266:0x03d4, B:267:0x03d7, B:142:0x0207, B:144:0x020f, B:147:0x0219, B:150:0x0225, B:152:0x022d, B:155:0x0237, B:158:0x0242, B:161:0x024d, B:164:0x0258, B:166:0x0260, B:168:0x0268, B:171:0x0272, B:173:0x0280, B:176:0x028a, B:179:0x0295, B:181:0x029d, B:183:0x02ab, B:185:0x02b9, B:188:0x02c9, B:190:0x02d7, B:193:0x02e1, B:195:0x02e9, B:197:0x02f1, B:199:0x02f9, B:202:0x0303, B:204:0x030b, B:207:0x031b, B:209:0x0323, B:212:0x032d, B:214:0x0335, B:217:0x033f, B:219:0x0347, B:222:0x0350, B:225:0x035c, B:228:0x0368, B:231:0x0374, B:233:0x037c, B:236:0x0385, B:238:0x038d, B:241:0x0396, B:14:0x0048, B:15:0x0050, B:114:0x01c1, B:17:0x0055, B:20:0x0061, B:23:0x006c, B:26:0x0078, B:29:0x0084, B:32:0x008f, B:35:0x009b, B:38:0x00a6, B:41:0x00b2, B:44:0x00be, B:47:0x00c9, B:50:0x00d5, B:53:0x00e0, B:56:0x00eb, B:59:0x00f6, B:62:0x0102, B:65:0x010d, B:68:0x0119, B:71:0x0125, B:74:0x0131, B:77:0x013d, B:80:0x0149, B:83:0x0155, B:86:0x0161, B:89:0x016c, B:92:0x0177, B:95:0x0182, B:98:0x018d, B:101:0x0198, B:104:0x01a2, B:107:0x01ac, B:110:0x01b6), top: B:273:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0207 A[Catch: all -> 0x03e5, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0017, B:9:0x001e, B:138:0x01fb, B:139:0x01fe, B:259:0x03c3, B:260:0x03c6, B:262:0x03cb, B:265:0x03d1, B:266:0x03d4, B:267:0x03d7, B:142:0x0207, B:144:0x020f, B:147:0x0219, B:150:0x0225, B:152:0x022d, B:155:0x0237, B:158:0x0242, B:161:0x024d, B:164:0x0258, B:166:0x0260, B:168:0x0268, B:171:0x0272, B:173:0x0280, B:176:0x028a, B:179:0x0295, B:181:0x029d, B:183:0x02ab, B:185:0x02b9, B:188:0x02c9, B:190:0x02d7, B:193:0x02e1, B:195:0x02e9, B:197:0x02f1, B:199:0x02f9, B:202:0x0303, B:204:0x030b, B:207:0x031b, B:209:0x0323, B:212:0x032d, B:214:0x0335, B:217:0x033f, B:219:0x0347, B:222:0x0350, B:225:0x035c, B:228:0x0368, B:231:0x0374, B:233:0x037c, B:236:0x0385, B:238:0x038d, B:241:0x0396, B:14:0x0048, B:15:0x0050, B:114:0x01c1, B:17:0x0055, B:20:0x0061, B:23:0x006c, B:26:0x0078, B:29:0x0084, B:32:0x008f, B:35:0x009b, B:38:0x00a6, B:41:0x00b2, B:44:0x00be, B:47:0x00c9, B:50:0x00d5, B:53:0x00e0, B:56:0x00eb, B:59:0x00f6, B:62:0x0102, B:65:0x010d, B:68:0x0119, B:71:0x0125, B:74:0x0131, B:77:0x013d, B:80:0x0149, B:83:0x0155, B:86:0x0161, B:89:0x016c, B:92:0x0177, B:95:0x0182, B:98:0x018d, B:101:0x0198, B:104:0x01a2, B:107:0x01ac, B:110:0x01b6), top: B:273:0x0003 }] */
    @Override // defpackage.nnw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized nnr[] a(Uri uri, Map map) {
        ArrayList arrayList;
        char c2;
        int i;
        String lastPathSegment;
        arrayList = new ArrayList(21);
        List list = (List) map.get(ffho.a);
        String str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
        if (str == null) {
            i = -1;
            if (i != -1) {
                e(i, arrayList);
            }
            lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                int i2 = (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) ? 0 : lastPathSegment.endsWith(".ac4") ? 1 : (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) ? 2 : lastPathSegment.endsWith(".amr") ? 3 : lastPathSegment.endsWith(".flac") ? 4 : lastPathSegment.endsWith(".flv") ? 5 : (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) ? 15 : (lastPathSegment.startsWith(".mk", lastPathSegment.length() + (-4)) || lastPathSegment.endsWith(".webm")) ? 6 : lastPathSegment.endsWith(".mp3") ? 7 : (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() + (-4)) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() + (-5)) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() + (-5))) ? 8 : (lastPathSegment.startsWith(".og", lastPathSegment.length() + (-4)) || lastPathSegment.endsWith(".opus")) ? 9 : (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) ? 10 : (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() + (-4))) ? 11 : (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) ? 12 : (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) ? 13 : (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) ? 14 : lastPathSegment.endsWith(".avi") ? 16 : lastPathSegment.endsWith(".png") ? 17 : lastPathSegment.endsWith(".webp") ? 18 : (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) ? 19 : (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) ? 20 : lastPathSegment.endsWith(".avif") ? 21 : -1;
                if (i2 != -1 && i2 != i) {
                    e(i2, arrayList);
                }
                int[] iArr = b;
                for (int i3 = 0; i3 < 21; i3++) {
                    int i4 = iArr[i3];
                    if (i4 != i && i4 != i2) {
                        e(i4, arrayList);
                    }
                }
            }
        } else {
            String strF = mbw.f(str);
            switch (strF.hashCode()) {
                case -2123537834:
                    if (strF.equals("audio/eac3-joc")) {
                        c2 = 2;
                        break;
                    } else {
                        c2 = 65535;
                        break;
                    }
                case -1662384011:
                    if (strF.equals("video/mp2p")) {
                        c2 = 20;
                        break;
                    }
                    break;
                case -1662384007:
                    if (strF.equals("video/mp2t")) {
                        c2 = 21;
                        break;
                    }
                    break;
                case -1662095187:
                    if (strF.equals("video/webm")) {
                        c2 = '\f';
                        break;
                    }
                    break;
                case -1606874997:
                    if (strF.equals("audio/amr-wb")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case -1487656890:
                    if (strF.equals("image/avif")) {
                        c2 = 31;
                        break;
                    }
                    break;
                case -1487464693:
                    if (strF.equals("image/heic")) {
                        c2 = 30;
                        break;
                    }
                    break;
                case -1487464690:
                    if (strF.equals("image/heif")) {
                        c2 = 29;
                        break;
                    }
                    break;
                case -1487394660:
                    if (strF.equals("image/jpeg")) {
                        c2 = 24;
                        break;
                    }
                    break;
                case -1487018032:
                    if (strF.equals("image/webp")) {
                        c2 = 27;
                        break;
                    }
                    break;
                case -1248337486:
                    if (strF.equals("application/mp4")) {
                        c2 = 18;
                        break;
                    }
                    break;
                case -1079884372:
                    if (strF.equals("video/x-msvideo")) {
                        c2 = 25;
                        break;
                    }
                    break;
                case -1004728940:
                    if (strF.equals("text/vtt")) {
                        c2 = 23;
                        break;
                    }
                    break;
                case -879272239:
                    if (strF.equals("image/bmp")) {
                        c2 = 28;
                        break;
                    }
                    break;
                case -879258763:
                    if (strF.equals("image/png")) {
                        c2 = 26;
                        break;
                    }
                    break;
                case -387023398:
                    if (strF.equals("audio/x-matroska")) {
                        c2 = 11;
                        break;
                    }
                    break;
                case -43467528:
                    if (strF.equals("application/webm")) {
                        c2 = 14;
                        break;
                    }
                    break;
                case 13915911:
                    if (strF.equals("video/x-flv")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 187078296:
                    if (strF.equals("audio/ac3")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 187078297:
                    if (strF.equals("audio/ac4")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 187078669:
                    if (strF.equals("audio/amr")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 187090232:
                    if (strF.equals("audio/mp4")) {
                        c2 = 17;
                        break;
                    }
                    break;
                case 187091926:
                    if (strF.equals("audio/ogg")) {
                        c2 = 19;
                        break;
                    }
                    break;
                case 187099443:
                    if (strF.equals("audio/wav")) {
                        c2 = 22;
                        break;
                    }
                    break;
                case 1331848029:
                    if (strF.equals("video/mp4")) {
                        c2 = 16;
                        break;
                    }
                    break;
                case 1503095341:
                    if (strF.equals("audio/3gpp")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1504578661:
                    if (strF.equals("audio/eac3")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 1504619009:
                    if (strF.equals("audio/flac")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1504824762:
                    if (strF.equals("audio/midi")) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case 1504831518:
                    if (strF.equals("audio/mpeg")) {
                        c2 = 15;
                        break;
                    }
                    break;
                case 1505118770:
                    if (strF.equals("audio/webm")) {
                        c2 = '\r';
                        break;
                    }
                    break;
                case 2039520277:
                    if (strF.equals("video/x-matroska")) {
                        c2 = '\n';
                        break;
                    }
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                case 1:
                case 2:
                    i = 0;
                    break;
                case 3:
                    i = 1;
                    break;
                case 4:
                case 5:
                case 6:
                    i = 3;
                    break;
                case 7:
                    i = 4;
                    break;
                case '\b':
                    i = 5;
                    break;
                case '\t':
                    i = 15;
                    break;
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case 14:
                    i = 6;
                    break;
                case 15:
                    i = 7;
                    break;
                case 16:
                case 17:
                case 18:
                    i = 8;
                    break;
                case 19:
                    i = 9;
                    break;
                case 20:
                    i = 10;
                    break;
                case 21:
                    i = 11;
                    break;
                case 22:
                    i = 12;
                    break;
                case 23:
                    i = 13;
                    break;
                case 24:
                    i = 14;
                    break;
                case 25:
                    i = 16;
                    break;
                case 26:
                    i = 17;
                    break;
                case 27:
                    i = 18;
                    break;
                case 28:
                    i = 19;
                    break;
                case 29:
                case 30:
                    i = 20;
                    break;
                case 31:
                    i = 21;
                    break;
                default:
                    i = -1;
                    break;
            }
            if (i != -1) {
            }
            lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
            }
        }
        return (nnr[]) arrayList.toArray(new nnr[arrayList.size()]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final synchronized void b(boolean z) {
        this.f = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void c() {
        this.h = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void d(nvl nvlVar) {
        this.g = nvlVar;
    }
}
