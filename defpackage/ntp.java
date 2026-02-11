package defpackage;

import com.android.vcard.VCardConfig;
import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ntp implements nnr, noq {
    private long A;
    private int B;
    private nrn C;
    private final nvl a;
    private final int b;
    private final mfr c;
    private final mfr d;
    private final mfr e;
    private final mfr f;
    private final ArrayDeque g;
    private final ntu h;
    private final List i;
    private ekgb j;
    private int k;
    private int l;
    private long m;
    private int n;
    private mfr o;
    private int p;
    private int q;
    private int r;
    private int s;
    private boolean t;
    private boolean u;
    private long v;
    private nnu w;
    private nto[] x;
    private long[][] y;
    private int z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public ntp() {
        this(nvl.a, 16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int h(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int i(ntz ntzVar, long j) {
        int iA = ntzVar.a(j);
        return iA == -1 ? ntzVar.b(j) : iA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static long j(ntz ntzVar, long j, long j2) {
        int i = i(ntzVar, j);
        return i == -1 ? j2 : Math.min(ntzVar.c[i], j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k() {
        this.k = 0;
        this.n = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[INVOKE, CONST] complete}, expected: {[INVOKE] complete} */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0227, code lost:
    
        r13 = "image/png";
        r12 = 14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x022c, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x022d, code lost:
    
        if (r13 != null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x022f, code lost:
    
        defpackage.mff.f("MetadataUtil", "Unrecognized cover art flags: " + r12);
        r21 = r5;
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0248, code lost:
    
        r7.L(4);
        r10 = r10 - 16;
        r0 = new byte[r10];
        r7.F(r0, 0, r10);
        r21 = r5;
        r13 = new defpackage.nqx(r13, null, 3, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x025f, code lost:
    
        r21 = r5;
        defpackage.mff.f("MetadataUtil", "Failed to parse cover art attribute");
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0267, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0268, code lost:
    
        r7.K(r11);
        r34 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x026f, code lost:
    
        r21 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0275, code lost:
    
        if (r12 != 1631670868) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0277, code lost:
    
        r0 = defpackage.ntl.d(1631670868, "TPE2", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0280, code lost:
    
        r7.K(r11);
        r34 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x028a, code lost:
    
        if (r12 != 1936682605) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x028c, code lost:
    
        r0 = defpackage.ntl.d(1936682605, "TSOT", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0299, code lost:
    
        if (r12 != 1936679276) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x029b, code lost:
    
        r0 = defpackage.ntl.d(1936679276, "TSOA", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02a8, code lost:
    
        if (r12 != 1936679282) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02aa, code lost:
    
        r0 = defpackage.ntl.d(1936679282, "TSOP", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02b7, code lost:
    
        if (r12 != 1936679265) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02b9, code lost:
    
        r0 = defpackage.ntl.d(1936679265, "TSO2", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02c6, code lost:
    
        if (r12 != 1936679791) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02c8, code lost:
    
        r0 = defpackage.ntl.d(1936679791, "TSOC", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02d5, code lost:
    
        if (r12 != 1920233063) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02d7, code lost:
    
        r0 = defpackage.ntl.b(1920233063, "ITUNESADVISORY", r7, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02e5, code lost:
    
        if (r12 != 1885823344) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02e7, code lost:
    
        r0 = defpackage.ntl.b(1885823344, "ITUNESGAPLESS", r7, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02f6, code lost:
    
        if (r12 != 1936683886) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02f8, code lost:
    
        r0 = defpackage.ntl.d(1936683886, "TVSHOWSORT", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0306, code lost:
    
        if (r12 != 1953919848) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0308, code lost:
    
        r0 = defpackage.ntl.d(1953919848, "TVSHOW", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0316, code lost:
    
        if (r12 != 757935405) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0318, code lost:
    
        r0 = null;
        r5 = null;
        r10 = r19;
        r12 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x031d, code lost:
    
        r13 = r7.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x031f, code lost:
    
        if (r13 >= r11) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0321, code lost:
    
        r31 = r7.e();
        r32 = r12;
        r12 = r7.e();
        r7.L(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0334, code lost:
    
        if (r12 != 1835360622) goto L401;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0336, code lost:
    
        r0 = r7.x(r31 - 12);
        r12 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x033f, code lost:
    
        r13 = r31 - 12;
        r34 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0346, code lost:
    
        if (r12 != 1851878757) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0348, code lost:
    
        r5 = r7.x(r13);
        r12 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x034e, code lost:
    
        r3 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0354, code lost:
    
        if (r12 != 1684108385) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0357, code lost:
    
        r31 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0359, code lost:
    
        if (r12 != 1684108385) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x035b, code lost:
    
        r10 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x035d, code lost:
    
        r7.L(r13);
        r12 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0363, code lost:
    
        r34 = r3;
        r32 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0367, code lost:
    
        if (r0 == null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0369, code lost:
    
        if (r5 == null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x036d, code lost:
    
        if (r10 != r19) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0370, code lost:
    
        r7.K(r10);
        r7.L(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0383, code lost:
    
        r13 = new defpackage.nri(r0, r5, r7.x(r32 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0385, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0386, code lost:
    
        r7.K(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x038b, code lost:
    
        r34 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0392, code lost:
    
        r34 = r3;
        r21 = r5;
        r3 = 16777215 & r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x039d, code lost:
    
        if (r3 != 6516084) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x039f, code lost:
    
        r3 = r7.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03aa, code lost:
    
        if (r7.e() != 1684108385) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x03ac, code lost:
    
        r7.L(8);
        r0 = r7.x(r3 - 16);
        r3 = new defpackage.nrb("und", r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03bf, code lost:
    
        defpackage.mff.f("MetadataUtil", "Failed to parse comment attribute: ".concat(defpackage.mgi.e(r12)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03cc, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03cd, code lost:
    
        r7.K(r11);
        r0 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x03d3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x03dc, code lost:
    
        if (r3 == 7233901) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03e1, code lost:
    
        if (r3 != 7631467) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x03e8, code lost:
    
        if (r3 == 6516589) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03ed, code lost:
    
        if (r3 != 7828084) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03f4, code lost:
    
        if (r3 != 6578553) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x03f6, code lost:
    
        r0 = defpackage.ntl.d(r12, "TDRC", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0401, code lost:
    
        if (r3 != 4280916) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0403, code lost:
    
        r0 = defpackage.ntl.d(r12, "TPE1", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x040d, code lost:
    
        if (r3 != 7630703) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x040f, code lost:
    
        r0 = defpackage.ntl.d(r12, "TSSE", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0419, code lost:
    
        if (r3 != 6384738) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x041b, code lost:
    
        r0 = defpackage.ntl.d(r12, "TALB", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0425, code lost:
    
        if (r3 != 7108978) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0427, code lost:
    
        r0 = defpackage.ntl.d(r12, "USLT", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0431, code lost:
    
        if (r3 != 6776174) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0433, code lost:
    
        r0 = defpackage.ntl.d(r12, "TCON", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x043d, code lost:
    
        if (r3 != 6779504) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x043f, code lost:
    
        r0 = defpackage.ntl.d(r12, "TIT1", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0446, code lost:
    
        defpackage.mff.b("MetadataUtil", "Skipped unknown metadata entry: " + defpackage.mgi.e(r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x045e, code lost:
    
        r7.K(r11);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0463, code lost:
    
        r0 = defpackage.ntl.d(r12, "TCOM", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x046a, code lost:
    
        r0 = defpackage.ntl.d(r12, "TIT2", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0470, code lost:
    
        r7.K(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0473, code lost:
    
        if (r0 == null) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0475, code lost:
    
        r2.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0478, code lost:
    
        r5 = r21;
        r0 = r30;
        r3 = r34;
        r19 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0488, code lost:
    
        r7.K(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x048b, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x048c, code lost:
    
        r30 = r0;
        r34 = r3;
        r21 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0499, code lost:
    
        if (r2.isEmpty() == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x049c, code lost:
    
        r0 = new defpackage.mbt(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x016c, code lost:
    
        r7.K(r11);
        r7.L(r10);
        r2 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0177, code lost:
    
        r11 = r7.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0179, code lost:
    
        if (r11 >= r15) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x017b, code lost:
    
        r11 = r11 + r7.e();
        r12 = r7.e();
        r10 = (r12 >> 24) & 255;
        r30 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x018f, code lost:
    
        if (r10 == 169) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0193, code lost:
    
        if (r10 != 253) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x019a, code lost:
    
        if (r12 != 1735291493) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x019c, code lost:
    
        r10 = defpackage.nrh.a(defpackage.ntl.a(r7) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01a6, code lost:
    
        if (r10 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01a8, code lost:
    
        r0 = new defpackage.nrl("TCON", null, defpackage.ekgb.r(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b5, code lost:
    
        defpackage.mff.f("MetadataUtil", "Failed to parse standard genre code");
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01bf, code lost:
    
        if (r12 != 1684632427) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01c1, code lost:
    
        r13 = defpackage.ntl.c(1684632427, "TPOS", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01c7, code lost:
    
        r7.K(r11);
        r34 = r3;
        r21 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ce, code lost:
    
        r0 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01d7, code lost:
    
        if (r12 != 1953655662) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01d9, code lost:
    
        r13 = defpackage.ntl.c(1953655662, "TRCK", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01e3, code lost:
    
        if (r12 != 1953329263) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01e5, code lost:
    
        r0 = defpackage.ntl.b(1953329263, "TBPM", r7, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01ed, code lost:
    
        r7.K(r11);
        r34 = r3;
        r21 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01f8, code lost:
    
        if (r12 != 1668311404) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01fa, code lost:
    
        r0 = defpackage.ntl.b(1668311404, "TCMP", r7, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0205, code lost:
    
        if (r12 != 1668249202) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0207, code lost:
    
        r10 = r7.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0212, code lost:
    
        if (r7.e() != 1684108385) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0214, code lost:
    
        r12 = defpackage.ntd.a(r7.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x021e, code lost:
    
        if (r12 != 13) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0220, code lost:
    
        r13 = "image/jpeg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0225, code lost:
    
        if (r12 != 14) goto L101;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0772 A[LOOP:10: B:353:0x076f->B:355:0x0772, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void l(long j) {
        int i;
        mbt mbtVar;
        mgh mghVarB;
        ArrayDeque arrayDeque;
        ArrayList arrayList;
        boolean z;
        mbt mbtVar2;
        List listG;
        int i2;
        nto[] ntoVarArr;
        int i3;
        int i4;
        mbt mbtVar3;
        int i5;
        mbt mbtVar4;
        List list;
        int i6;
        mbt mbtVar5;
        mbt mbtVar6;
        mbt mbtVar7;
        nof nofVar;
        ArrayList arrayList2;
        ArrayDeque arrayDeque2;
        ArrayList arrayList3;
        boolean z2;
        int i7;
        char c;
        mbt mbtVar8;
        int iK;
        mge mgeVar;
        while (true) {
            ArrayDeque arrayDeque3 = this.g;
            if (arrayDeque3.isEmpty() || ((mgg) arrayDeque3.peek()).a != j) {
                break;
            }
            mgg mggVar = (mgg) arrayDeque3.pop();
            if (mggVar.d == 1836019574) {
                int i8 = 1835365473;
                mgg mggVarA = mggVar.a(1835365473);
                new ArrayList();
                int i9 = 1684108385;
                int i10 = 8;
                if (mggVarA != null) {
                    int i11 = ntd.a;
                    mgh mghVarB2 = mggVarA.b(1751411826);
                    mgh mghVarB3 = mggVarA.b(1801812339);
                    mgh mghVarB4 = mggVarA.b(1768715124);
                    if (mghVarB2 == null || mghVarB3 == null || mghVarB4 == null) {
                        i = -1;
                    } else {
                        if (ntd.c(mghVarB2.a) != 1835299937) {
                            mbtVar = null;
                            i = -1;
                        } else {
                            mfr mfrVar = mghVarB3.a;
                            mfrVar.K(12);
                            int iE = mfrVar.e();
                            String[] strArr = new String[iE];
                            for (int i12 = 0; i12 < iE; i12++) {
                                int iE2 = mfrVar.e();
                                mfrVar.L(4);
                                strArr[i12] = mfrVar.y(iE2 - 8);
                            }
                            i = -1;
                            mfr mfrVar2 = mghVarB4.a;
                            mfrVar2.K(8);
                            ArrayList arrayList4 = new ArrayList();
                            while (mfrVar2.a() > 8) {
                                int iE3 = mfrVar2.b + mfrVar2.e();
                                int iE4 = mfrVar2.e() - 1;
                                if (iE4 < 0 || iE4 >= iE) {
                                    mff.f("BoxParsers", "Skipped metadata with unknown key index: " + iE4);
                                } else {
                                    String str = strArr[iE4];
                                    while (true) {
                                        int i13 = mfrVar2.b;
                                        if (i13 >= iE3) {
                                            mgeVar = null;
                                            break;
                                        }
                                        int iE5 = mfrVar2.e();
                                        if (mfrVar2.e() == i9) {
                                            int iE6 = mfrVar2.e();
                                            int iE7 = mfrVar2.e();
                                            int i14 = iE5 - 16;
                                            byte[] bArr = new byte[i14];
                                            mfrVar2.F(bArr, 0, i14);
                                            mgeVar = new mge(str, bArr, iE7, iE6);
                                            break;
                                        }
                                        mfrVar2.K(i13 + iE5);
                                        i9 = 1684108385;
                                    }
                                    if (mgeVar != null) {
                                        arrayList4.add(mgeVar);
                                    }
                                }
                                mfrVar2.K(iE3);
                                i9 = 1684108385;
                            }
                            if (!arrayList4.isEmpty()) {
                                mbtVar = new mbt(arrayList4);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        boolean z3 = this.B != 1;
                        nof nofVar2 = new nof();
                        mghVarB = mggVar.b(1969517665);
                        if (mghVarB == null) {
                            mfr mfrVar3 = mghVarB.a;
                            int i15 = ntd.a;
                            mfrVar3.K(8);
                            mbt mbtVar9 = new mbt(new mbs[0]);
                            while (mfrVar3.a() >= i10) {
                                int i16 = mfrVar3.b;
                                int iE8 = i16 + mfrVar3.e();
                                int iE9 = mfrVar3.e();
                                if (iE9 == i8) {
                                    mfrVar3.K(i16);
                                    mfrVar3.L(i10);
                                    ntd.h(mfrVar3);
                                    while (true) {
                                        int i17 = mfrVar3.b;
                                        if (i17 >= iE8) {
                                            arrayDeque2 = arrayDeque3;
                                            arrayList3 = arrayList5;
                                            z2 = z3;
                                            break;
                                        } else {
                                            int iE10 = mfrVar3.e() + i17;
                                            if (mfrVar3.e() == 1768715124) {
                                                break;
                                            }
                                            mfrVar3.K(iE10);
                                            i10 = 8;
                                            i = -1;
                                        }
                                    }
                                    mbt mbtVar10 = null;
                                    mbtVar9 = mbtVar9.d(mbtVar10);
                                    i7 = 8;
                                } else {
                                    arrayDeque2 = arrayDeque3;
                                    arrayList3 = arrayList5;
                                    z2 = z3;
                                    if (iE9 == 1936553057) {
                                        mfrVar3.K(i16);
                                        mfrVar3.L(12);
                                        while (true) {
                                            int i18 = mfrVar3.b;
                                            if (i18 >= iE8) {
                                                i7 = 8;
                                                c = '\f';
                                                break;
                                            }
                                            int iE11 = mfrVar3.e();
                                            if (mfrVar3.e() != 1935766900) {
                                                mfrVar3.K(i18 + iE11);
                                            } else if (iE11 < 16) {
                                                mbtVar8 = null;
                                                i7 = 8;
                                                c = '\f';
                                            } else {
                                                mfrVar3.L(4);
                                                int i19 = -1;
                                                int i20 = 0;
                                                for (int i21 = 0; i21 < 2; i21++) {
                                                    int iJ = mfrVar3.j();
                                                    int iJ2 = mfrVar3.j();
                                                    if (iJ == 0) {
                                                        i19 = iJ2;
                                                    } else if (iJ == 1) {
                                                        i20 = iJ2;
                                                    }
                                                }
                                                if (i19 != 12) {
                                                    if (i19 != 13) {
                                                        if (i19 == 21) {
                                                            i7 = 8;
                                                            if (mfrVar3.a() < 8) {
                                                                c = '\f';
                                                            } else if (mfrVar3.b + 8 > iE8) {
                                                                iK = -2147483647;
                                                                c = '\f';
                                                                if (iK != -2147483647) {
                                                                    break;
                                                                } else {
                                                                    mbtVar8 = new mbt(new nrq(iK, i20));
                                                                }
                                                            } else {
                                                                int iE12 = mfrVar3.e();
                                                                int iE13 = mfrVar3.e();
                                                                c = '\f';
                                                                if (iE12 >= 12 && iE13 == 1936877170) {
                                                                    iK = mfrVar3.k();
                                                                }
                                                                if (iK != -2147483647) {
                                                                }
                                                            }
                                                            iK = -2147483647;
                                                            if (iK != -2147483647) {
                                                                break;
                                                            }
                                                        } else {
                                                            iK = -2147483647;
                                                        }
                                                    } else {
                                                        iK = 120;
                                                    }
                                                } else {
                                                    iK = 240;
                                                }
                                                i7 = 8;
                                                c = '\f';
                                                if (iK != -2147483647) {
                                                }
                                            }
                                        }
                                        mbtVar8 = null;
                                        mbtVar9 = mbtVar9.d(mbtVar8);
                                    } else {
                                        i7 = 8;
                                        if (iE9 == -1451722374) {
                                            mbtVar9 = mbtVar9.d(ntd.d(mfrVar3));
                                        }
                                    }
                                }
                                mfrVar3.K(iE8);
                                i10 = i7;
                                z3 = z2;
                                arrayDeque3 = arrayDeque2;
                                arrayList5 = arrayList3;
                                i8 = 1835365473;
                                i = -1;
                            }
                            arrayDeque = arrayDeque3;
                            arrayList = arrayList5;
                            z = z3;
                            nofVar2.b(mbtVar9);
                            mbtVar2 = mbtVar9;
                        } else {
                            arrayDeque = arrayDeque3;
                            arrayList = arrayList5;
                            z = z3;
                            mbtVar2 = null;
                        }
                        mgh mghVarB5 = mggVar.b(1836476516);
                        mee.f(mghVarB5);
                        mbt mbtVar11 = new mbt(ntd.e(mghVarB5.a));
                        int i22 = this.b;
                        nof nofVar3 = nofVar2;
                        listG = ntd.g(mggVar, nofVar3, -9223372036854775807L, null, 1 != (i22 & 1), z, new ejvr() { // from class: ntn
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                return (ntw) obj;
                            }
                        });
                        String strA = ntm.a(listG);
                        int size = -1;
                        i2 = 0;
                        int i23 = 0;
                        long jMax = -9223372036854775807L;
                        while (i2 < listG.size()) {
                            ntz ntzVar = (ntz) listG.get(i2);
                            if (ntzVar.b == 0) {
                                mbtVar3 = mbtVar2;
                                mbtVar4 = mbtVar11;
                                i6 = i22;
                                nofVar = nofVar3;
                                i5 = i23;
                                arrayList2 = arrayList;
                                list = listG;
                            } else {
                                ntw ntwVar = ntzVar.a;
                                mbtVar3 = mbtVar2;
                                nnu nnuVar = this.w;
                                i5 = i23 + 1;
                                mbtVar4 = mbtVar11;
                                int i24 = ntwVar.b;
                                nto ntoVar = new nto(ntwVar, ntzVar, nnuVar.p(i23, i24));
                                int i25 = i22;
                                list = listG;
                                long j2 = ntwVar.e;
                                if (j2 == -9223372036854775807L) {
                                    j2 = ntzVar.h;
                                }
                                i6 = i25;
                                nox noxVar = ntoVar.c;
                                noxVar.v();
                                jMax = Math.max(jMax, j2);
                                mau mauVar = ntwVar.g;
                                int i26 = "audio/true-hd".equals(mauVar.o) ? ntzVar.e * 16 : ntzVar.e + 30;
                                mat matVar = new mat(mauVar);
                                matVar.n = i26;
                                if (i24 == 2) {
                                    int i27 = mauVar.f;
                                    if ((i6 & 8) != 0) {
                                        i27 |= size == -1 ? 1 : 2;
                                    }
                                    matVar.f = i27;
                                    i24 = 2;
                                }
                                if (i24 == 1 && nofVar3.a()) {
                                    matVar.H = nofVar3.a;
                                    matVar.I = nofVar3.b;
                                }
                                mbt mbtVar12 = mauVar.l;
                                mbt[] mbtVarArr = new mbt[3];
                                List list2 = this.i;
                                if (list2.isEmpty()) {
                                    mbtVar5 = mbtVar12;
                                    mbtVar6 = null;
                                } else {
                                    mbtVar5 = mbtVar12;
                                    mbtVar6 = new mbt(list2);
                                }
                                mbtVarArr[0] = mbtVar6;
                                mbtVarArr[1] = mbtVar3;
                                mbtVarArr[2] = mbtVar4;
                                if (mbtVar5 != null) {
                                    mbtVar7 = mbtVar5;
                                    nofVar = nofVar3;
                                } else {
                                    nofVar = nofVar3;
                                    mbtVar7 = new mbt(new mbs[0]);
                                }
                                if (mbtVar != null) {
                                    int i28 = 0;
                                    while (i28 < mbtVar.a()) {
                                        mbs mbsVarB = mbtVar.b(i28);
                                        int i29 = i28;
                                        if (mbsVarB instanceof mge) {
                                            mge mgeVar2 = (mge) mbsVarB;
                                            if (!mgeVar2.a.equals("com.android.capture.fps")) {
                                                mbtVar7 = mbtVar7.c(mgeVar2);
                                            } else if (i24 == 2) {
                                                mbtVar7 = mbtVar7.c(mgeVar2);
                                            }
                                        }
                                        i28 = i29 + 1;
                                    }
                                }
                                for (int i30 = 0; i30 < 3; i30++) {
                                    mbtVar7 = mbtVar7.d(mbtVarArr[i30]);
                                }
                                if (mbtVar7.a() > 0) {
                                    matVar.k = mbtVar7;
                                }
                                matVar.a(strA);
                                noxVar.i(new mau(matVar));
                                if (i24 == 2 && size == -1) {
                                    size = arrayList.size();
                                }
                                arrayList2 = arrayList;
                                arrayList2.add(ntoVar);
                            }
                            i2++;
                            arrayList = arrayList2;
                            listG = list;
                            mbtVar2 = mbtVar3;
                            i23 = i5;
                            mbtVar11 = mbtVar4;
                            i22 = i6;
                            nofVar3 = nofVar;
                        }
                        this.z = size;
                        this.A = jMax;
                        ntoVarArr = (nto[]) arrayList.toArray(new nto[0]);
                        this.x = ntoVarArr;
                        int length = ntoVarArr.length;
                        long[][] jArr = new long[length][];
                        int[] iArr = new int[length];
                        long[] jArr2 = new long[length];
                        boolean[] zArr = new boolean[length];
                        for (i3 = 0; i3 < ntoVarArr.length; i3++) {
                            jArr[i3] = new long[ntoVarArr[i3].b.b];
                            jArr2[i3] = ntoVarArr[i3].b.f[0];
                        }
                        long j3 = 0;
                        i4 = 0;
                        while (i4 < ntoVarArr.length) {
                            long j4 = Long.MAX_VALUE;
                            int i31 = -1;
                            for (int i32 = 0; i32 < ntoVarArr.length; i32++) {
                                if (!zArr[i32]) {
                                    long j5 = jArr2[i32];
                                    if (j5 <= j4) {
                                        i31 = i32;
                                        j4 = j5;
                                    }
                                }
                            }
                            int i33 = iArr[i31];
                            long[] jArr3 = jArr[i31];
                            jArr3[i33] = j3;
                            ntz ntzVar2 = ntoVarArr[i31].b;
                            j3 += ntzVar2.d[i33];
                            int i34 = i33 + 1;
                            iArr[i31] = i34;
                            if (i34 < jArr3.length) {
                                jArr2[i31] = ntzVar2.f[i34];
                            } else {
                                zArr[i31] = true;
                                i4++;
                            }
                        }
                        this.y = jArr;
                        this.w.r();
                        this.w.w(this);
                        arrayDeque.clear();
                        this.k = 2;
                    }
                    mbtVar = null;
                    ArrayList arrayList52 = new ArrayList();
                    if (this.B != 1) {
                    }
                    nof nofVar22 = new nof();
                    mghVarB = mggVar.b(1969517665);
                    if (mghVarB == null) {
                    }
                    mgh mghVarB52 = mggVar.b(1836476516);
                    mee.f(mghVarB52);
                    mbt mbtVar112 = new mbt(ntd.e(mghVarB52.a));
                    int i222 = this.b;
                    nof nofVar32 = nofVar22;
                    listG = ntd.g(mggVar, nofVar32, -9223372036854775807L, null, 1 != (i222 & 1), z, new ejvr() { // from class: ntn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            return (ntw) obj;
                        }
                    });
                    String strA2 = ntm.a(listG);
                    int size2 = -1;
                    i2 = 0;
                    int i232 = 0;
                    long jMax2 = -9223372036854775807L;
                    while (i2 < listG.size()) {
                    }
                    this.z = size2;
                    this.A = jMax2;
                    ntoVarArr = (nto[]) arrayList.toArray(new nto[0]);
                    this.x = ntoVarArr;
                    int length2 = ntoVarArr.length;
                    long[][] jArr4 = new long[length2][];
                    int[] iArr2 = new int[length2];
                    long[] jArr22 = new long[length2];
                    boolean[] zArr2 = new boolean[length2];
                    while (i3 < ntoVarArr.length) {
                    }
                    long j32 = 0;
                    i4 = 0;
                    while (i4 < ntoVarArr.length) {
                    }
                    this.y = jArr4;
                    this.w.r();
                    this.w.w(this);
                    arrayDeque.clear();
                    this.k = 2;
                }
            } else if (!arrayDeque3.isEmpty()) {
                ((mgg) arrayDeque3.peek()).c(mggVar);
            }
        }
        if (this.k != 2) {
            k();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x02af A[SYNTHETIC] */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(nns nnsVar, non nonVar) throws mby {
        int i;
        int i2;
        int i3;
        long j;
        long j2;
        int i4;
        char c;
        boolean z;
        while (true) {
            int i5 = this.k;
            int i6 = 4;
            int i7 = 2;
            if (i5 == 0) {
                if (this.n == 0) {
                    mfr mfrVar = this.f;
                    if (!nnsVar.o(mfrVar.a, 0, 8, true)) {
                        if (this.B != 2 || (this.b & 2) == 0) {
                            return -1;
                        }
                        nox noxVarP = this.w.p(0, 4);
                        nrn nrnVar = this.C;
                        mbt mbtVar = nrnVar == null ? null : new mbt(nrnVar);
                        mat matVar = new mat();
                        matVar.k = mbtVar;
                        noxVarP.i(new mau(matVar));
                        this.w.r();
                        this.w.w(new nop(-9223372036854775807L));
                        return -1;
                    }
                    this.n = 8;
                    mfrVar.K(0);
                    this.m = mfrVar.r();
                    this.l = mfrVar.e();
                }
                long j3 = this.m;
                if (j3 == 1) {
                    mfr mfrVar2 = this.f;
                    nnsVar.j(mfrVar2.a, 8, 8);
                    this.n += 8;
                    this.m = mfrVar2.s();
                } else if (j3 == 0) {
                    long jD = nnsVar.d();
                    if (jD == -1) {
                        mgg mggVar = (mgg) this.g.peek();
                        jD = mggVar != null ? mggVar.a : -1L;
                    }
                    if (jD != -1) {
                        this.m = (jD - nnsVar.f()) + this.n;
                    }
                }
                long j4 = this.m;
                int i8 = this.n;
                if (j4 < i8) {
                    throw new mby("Atom size less than header length (unsupported).", null, false, 1);
                }
                int i9 = this.l;
                if (i9 == 1836019574 || i9 == 1953653099 || i9 == 1835297121 || i9 == 1835626086 || i9 == 1937007212 || i9 == 1701082227 || i9 == 1835365473 || i9 == 1635284069) {
                    long jF = nnsVar.f();
                    long j5 = this.m;
                    long j6 = jF + j5;
                    long j7 = this.n;
                    if (j5 != j7 && this.l == 1835365473) {
                        mfr mfrVar3 = this.e;
                        mfrVar3.G(8);
                        nnsVar.i(mfrVar3.a, 0, 8);
                        ntd.h(mfrVar3);
                        nnsVar.l(mfrVar3.b);
                        nnsVar.k();
                    }
                    long j8 = j6 - j7;
                    this.g.push(new mgg(this.l, j8));
                    if (this.m == this.n) {
                        l(j8);
                    } else {
                        k();
                    }
                } else if (i9 == 1835296868 || i9 == 1836476516 || i9 == 1751411826 || i9 == 1937011556 || i9 == 1937011827 || i9 == 1937011571 || i9 == 1668576371 || i9 == 1701606260 || i9 == 1937011555 || i9 == 1937011578 || i9 == 1937013298 || i9 == 1937007471 || i9 == 1668232756 || i9 == 1953196132 || i9 == 1718909296 || i9 == 1969517665 || i9 == 1801812339 || i9 == 1768715124) {
                    mee.c(i8 == 8);
                    mee.c(this.m <= 2147483647L);
                    mfr mfrVar4 = new mfr((int) this.m);
                    System.arraycopy(this.f.a, 0, mfrVar4.a, 0, 8);
                    this.o = mfrVar4;
                    this.k = 1;
                } else {
                    long jF2 = nnsVar.f();
                    long j9 = this.n;
                    long j10 = jF2 - j9;
                    if (this.l == 1836086884) {
                        this.C = new nrn(0L, j10, -9223372036854775807L, j10 + j9, this.m - j9);
                    }
                    this.o = null;
                    this.k = 1;
                }
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        ntu ntuVar = this.h;
                        List list = this.i;
                        int i10 = ntuVar.d;
                        if (i10 != 0) {
                            if (i10 != 1) {
                                short s = 2819;
                                if (i10 != 2) {
                                    long jF3 = nnsVar.f();
                                    int iD = (int) ((nnsVar.d() - nnsVar.f()) - ntuVar.e);
                                    mfr mfrVar5 = new mfr(iD);
                                    nnsVar.j(mfrVar5.a, 0, iD);
                                    int i11 = 0;
                                    while (true) {
                                        List list2 = ntuVar.c;
                                        if (i11 < list2.size()) {
                                            ntt nttVar = (ntt) list2.get(i11);
                                            mfrVar5.K((int) (nttVar.a - jF3));
                                            mfrVar5.L(i6);
                                            int iF = mfrVar5.f();
                                            String strY = mfrVar5.y(iF);
                                            switch (strY.hashCode()) {
                                                case -1711564334:
                                                    if (strY.equals("SlowMotion_Data")) {
                                                        i4 = 0;
                                                        break;
                                                    } else {
                                                        i4 = -1;
                                                        break;
                                                    }
                                                case -1332107749:
                                                    if (strY.equals("Super_SlowMotion_Edit_Data")) {
                                                        i4 = 3;
                                                        break;
                                                    }
                                                    break;
                                                case -1251387154:
                                                    if (strY.equals("Super_SlowMotion_Data")) {
                                                        i4 = 1;
                                                        break;
                                                    }
                                                    break;
                                                case -830665521:
                                                    if (strY.equals("Super_SlowMotion_Deflickering_On")) {
                                                        i4 = i6;
                                                        break;
                                                    }
                                                    break;
                                                case 1760745220:
                                                    if (strY.equals("Super_SlowMotion_BGM")) {
                                                        i4 = 2;
                                                        break;
                                                    }
                                                    break;
                                            }
                                            if (i4 == 0) {
                                                c = 2192;
                                            } else if (i4 == 1) {
                                                c = 2816;
                                            } else if (i4 == 2) {
                                                c = 2817;
                                            } else if (i4 == 3) {
                                                c = 2819;
                                            } else {
                                                if (i4 != i6) {
                                                    throw new mby("Invalid SEF name", null, true, 1);
                                                }
                                                c = 2820;
                                            }
                                            int i12 = nttVar.b - (iF + 8);
                                            if (c == 2192) {
                                                ArrayList arrayList = new ArrayList();
                                                List listI = ntu.b.i(mfrVar5.y(i12));
                                                for (int i13 = 0; i13 < listI.size(); i13++) {
                                                    List listI2 = ntu.a.i((CharSequence) listI.get(i13));
                                                    if (listI2.size() != 3) {
                                                        throw new mby(null, null, true, 1);
                                                    }
                                                    try {
                                                        arrayList.add(new nro(Long.parseLong((String) listI2.get(0)), Long.parseLong((String) listI2.get(1)), 1 << (Integer.parseInt((String) listI2.get(2)) - 1)));
                                                    } catch (NumberFormatException e) {
                                                        throw new mby(null, e, true, 1);
                                                    }
                                                }
                                                list.add(new nrp(arrayList));
                                            } else if (c != 2816 && c != 2817 && c != 2819 && c != 2820) {
                                                throw new IllegalStateException();
                                            }
                                            i11++;
                                            i6 = 4;
                                        } else {
                                            nonVar.a = 0L;
                                            i3 = 1;
                                        }
                                    }
                                } else {
                                    long jD2 = nnsVar.d();
                                    int i14 = ntuVar.e - 20;
                                    mfr mfrVar6 = new mfr(i14);
                                    nnsVar.j(mfrVar6.a, 0, i14);
                                    int i15 = 0;
                                    while (i15 < i14 / 12) {
                                        mfrVar6.L(i7);
                                        short sB = mfrVar6.B();
                                        if (sB != 2192 && sB != 2816 && sB != 2817 && sB != s) {
                                            if (sB != 2820) {
                                                mfrVar6.L(8);
                                            }
                                            i15++;
                                            s = 2819;
                                            i7 = 2;
                                        }
                                        ntuVar.c.add(new ntt((jD2 - ntuVar.e) - mfrVar6.f(), mfrVar6.f()));
                                        i15++;
                                        s = 2819;
                                        i7 = 2;
                                    }
                                    List list3 = ntuVar.c;
                                    if (list3.isEmpty()) {
                                        nonVar.a = 0L;
                                        i3 = 1;
                                        j2 = 0;
                                        j = 0;
                                    } else {
                                        ntuVar.d = 3;
                                        long j11 = ((ntt) list3.get(0)).a;
                                        nonVar.a = j11;
                                        j = j11;
                                        i3 = 1;
                                    }
                                }
                            } else {
                                mfr mfrVar7 = new mfr(8);
                                nnsVar.j(mfrVar7.a, 0, 8);
                                ntuVar.e = mfrVar7.f() + 8;
                                if (mfrVar7.e() != 1397048916) {
                                    nonVar.a = 0L;
                                    i3 = 1;
                                    j2 = 0;
                                    j = 0;
                                } else {
                                    long jF4 = nnsVar.f() - (ntuVar.e - 12);
                                    nonVar.a = jF4;
                                    ntuVar.d = 2;
                                    j = jF4;
                                    i3 = 1;
                                }
                            }
                            if (j == j2) {
                                k();
                            }
                            return i3;
                        }
                        long jD3 = nnsVar.d();
                        long j12 = (jD3 == -1 || jD3 < 8) ? 0L : jD3 - 8;
                        nonVar.a = j12;
                        i3 = 1;
                        ntuVar.d = 1;
                        j = j12;
                        j2 = 0;
                        if (j == j2) {
                        }
                        return i3;
                    }
                    long jF5 = nnsVar.f();
                    int i16 = this.p;
                    if (i16 == -1) {
                        int i17 = 0;
                        boolean z2 = true;
                        int i18 = -1;
                        int i19 = -1;
                        boolean z3 = true;
                        long j13 = Long.MAX_VALUE;
                        long j14 = Long.MAX_VALUE;
                        long j15 = Long.MAX_VALUE;
                        while (true) {
                            nto[] ntoVarArr = this.x;
                            if (i17 >= ntoVarArr.length) {
                                break;
                            }
                            nto ntoVar = ntoVarArr[i17];
                            int i20 = ntoVar.e;
                            ntz ntzVar = ntoVar.b;
                            if (i20 != ntzVar.b) {
                                long j16 = ntzVar.c[i20];
                                long[][] jArr = this.y;
                                String str = mgb.a;
                                long j17 = jArr[i17][i20];
                                long j18 = j16 - jF5;
                                boolean z4 = j18 < 0 || j18 >= 262144;
                                if (z4) {
                                    if (z4 == z2 && j18 < j15) {
                                        i19 = i17;
                                        z2 = z4;
                                        j15 = j18;
                                        j14 = j17;
                                    }
                                    if (j17 < j13) {
                                        i18 = i17;
                                        z3 = z4;
                                        j13 = j17;
                                    }
                                } else {
                                    if (!z2) {
                                        z2 = false;
                                        if (z4 == z2) {
                                        }
                                        if (j17 < j13) {
                                        }
                                    }
                                    i19 = i17;
                                    z2 = z4;
                                    j15 = j18;
                                    j14 = j17;
                                    if (j17 < j13) {
                                    }
                                }
                            }
                            i17++;
                        }
                        i16 = (j13 == Long.MAX_VALUE || !z3 || j14 < j13 + 10485760) ? i19 : i18;
                        this.p = i16;
                        if (i16 == -1) {
                            return -1;
                        }
                    }
                    nto ntoVar2 = this.x[i16];
                    nox noxVar = ntoVar2.c;
                    int i21 = ntoVar2.e;
                    ntz ntzVar2 = ntoVar2.b;
                    long j19 = ntzVar2.c[i21] + this.v;
                    int[] iArr = ntzVar2.d;
                    int i22 = iArr[i21];
                    noy noyVar = ntoVar2.d;
                    long j20 = (j19 - jF5) + this.q;
                    if (j20 < 0 || j20 >= 262144) {
                        nonVar.a = j19;
                        return 1;
                    }
                    ntw ntwVar = ntoVar2.a;
                    if (ntwVar.h == 1) {
                        j20 += 8;
                        i22 -= 8;
                    }
                    nnsVar.l((int) j20);
                    mau mauVar = ntwVar.g;
                    String str2 = mauVar.o;
                    if (!Objects.equals(str2, "video/avc")) {
                        Objects.equals(str2, "video/hevc");
                    }
                    this.t = true;
                    int i23 = ntwVar.k;
                    if (i23 == 0) {
                        if ("audio/ac4".equals(str2)) {
                            if (this.r == 0) {
                                mfr mfrVar8 = this.e;
                                nmw.b(i22, mfrVar8);
                                noxVar.m(mfrVar8, 7);
                                this.r += 7;
                            }
                            i22 += 7;
                        } else if (noyVar != null) {
                            noyVar.d(nnsVar);
                        }
                        while (true) {
                            int i24 = this.r;
                            if (i24 >= i22) {
                                break;
                            }
                            int iE = noxVar.e(nnsVar, i22 - i24, false);
                            this.q += iE;
                            this.r += iE;
                            this.s -= iE;
                        }
                    } else {
                        mfr mfrVar9 = this.d;
                        byte[] bArr = mfrVar9.a;
                        bArr[0] = 0;
                        bArr[1] = 0;
                        bArr[2] = 0;
                        int i25 = 4 - i23;
                        i22 += i25;
                        while (this.r < i22) {
                            int i26 = this.s;
                            if (i26 == 0) {
                                if (this.t || mgy.d(mauVar) + i23 > iArr[i21] - this.q) {
                                    i = i23;
                                    i2 = 0;
                                } else {
                                    int iD2 = mgy.d(mauVar);
                                    i = i23 + iD2;
                                    i2 = iD2;
                                }
                                nnsVar.j(bArr, i25, i);
                                this.q += i;
                                mfrVar9.K(0);
                                int iE2 = mfrVar9.e();
                                if (iE2 < 0) {
                                    throw new mby("Invalid NAL length", null, true, 1);
                                }
                                this.s = iE2 - i2;
                                mfr mfrVar10 = this.c;
                                mfrVar10.K(0);
                                noxVar.m(mfrVar10, 4);
                                this.r += 4;
                                if (i2 > 0) {
                                    noxVar.m(mfrVar9, i2);
                                    this.r += i2;
                                    if (mgy.k(bArr, i2, mauVar)) {
                                        this.t = true;
                                    }
                                }
                            } else {
                                int iE3 = noxVar.e(nnsVar, i26, false);
                                this.q += iE3;
                                this.r += iE3;
                                this.s -= iE3;
                            }
                        }
                    }
                    int i27 = i22;
                    long j21 = ntzVar2.f[i21];
                    int i28 = ntzVar2.g[i21];
                    if (!this.t) {
                        i28 |= VCardConfig.FLAG_APPEND_TYPE_PARAM;
                    }
                    int i29 = i28;
                    if (noyVar != null) {
                        noyVar.c(noxVar, j21, i29, i27, 0, null);
                        if (i21 + 1 == ntzVar2.b) {
                            noyVar.a(noxVar, null);
                        }
                    } else {
                        noxVar.o(j21, i29, i27, 0, null);
                    }
                    ntoVar2.e++;
                    this.p = -1;
                    this.q = 0;
                    this.r = 0;
                    this.s = 0;
                    this.t = false;
                    return 0;
                }
                long j22 = this.m - this.n;
                long jF6 = nnsVar.f() + j22;
                mfr mfrVar11 = this.o;
                if (mfrVar11 != null) {
                    nnsVar.j(mfrVar11.a, this.n, (int) j22);
                    if (this.l == 1718909296) {
                        this.u = true;
                        mfrVar11.K(8);
                        int iH = h(mfrVar11.e());
                        if (iH == 0) {
                            mfrVar11.L(4);
                            while (true) {
                                if (mfrVar11.a() <= 0) {
                                    iH = 0;
                                    break;
                                }
                                iH = h(mfrVar11.e());
                                if (iH != 0) {
                                    break;
                                }
                            }
                        }
                        this.B = iH;
                    } else {
                        ArrayDeque arrayDeque = this.g;
                        if (!arrayDeque.isEmpty()) {
                            ((mgg) arrayDeque.peek()).d(new mgh(this.l, mfrVar11));
                        }
                    }
                } else {
                    if (!this.u && this.l == 1835295092) {
                        this.B = 1;
                    }
                    if (j22 < 262144) {
                        nnsVar.l((int) j22);
                    } else {
                        nonVar.a = nnsVar.f() + j22;
                        z = true;
                        l(jF6);
                        if (z && this.k != 2) {
                            return 1;
                        }
                    }
                }
                z = false;
                l(jF6);
                if (z) {
                    continue;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.noq
    public final noo b(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int iB;
        long j6 = j;
        nto[] ntoVarArr = this.x;
        if (ntoVarArr.length == 0) {
            nor norVar = nor.a;
            return new noo(norVar, norVar);
        }
        int i = this.z;
        if (i != -1) {
            ntz ntzVar = ntoVarArr[i].b;
            int i2 = i(ntzVar, j6);
            if (i2 == -1) {
                nor norVar2 = nor.a;
                return new noo(norVar2, norVar2);
            }
            long[] jArr = ntzVar.f;
            long j7 = jArr[i2];
            long[] jArr2 = ntzVar.c;
            j2 = jArr2[i2];
            if (j7 >= j6 || i2 >= ntzVar.b - 1 || (iB = ntzVar.b(j6)) == -1 || iB == i2) {
                j5 = -9223372036854775807L;
                j4 = -1;
            } else {
                j5 = jArr[iB];
                j4 = jArr2[iB];
            }
            j3 = j5;
            j6 = j7;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -9223372036854775807L;
            j4 = -1;
        }
        int i3 = 0;
        while (true) {
            nto[] ntoVarArr2 = this.x;
            if (i3 >= ntoVarArr2.length) {
                break;
            }
            if (i3 != this.z) {
                ntz ntzVar2 = ntoVarArr2[i3].b;
                long j8 = j(ntzVar2, j6, j2);
                if (j3 != -9223372036854775807L) {
                    j4 = j(ntzVar2, j3, j4);
                }
                j2 = j8;
            }
            i3++;
        }
        nor norVar3 = new nor(j6, j2);
        return j3 == -9223372036854775807L ? new noo(norVar3, norVar3) : new noo(norVar3, new nor(j3, j4));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        if ((this.b & 16) == 0) {
            nnuVar = new nvo(nnuVar, this.a);
        }
        this.w = nnuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void e(long j, long j2) {
        this.g.clear();
        this.n = 0;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = false;
        if (j == 0) {
            if (this.k != 3) {
                k();
                return;
            }
            ntu ntuVar = this.h;
            ntuVar.c.clear();
            ntuVar.d = 0;
            this.i.clear();
            return;
        }
        for (nto ntoVar : this.x) {
            ntz ntzVar = ntoVar.b;
            int iA = ntzVar.a(j2);
            if (iA == -1) {
                iA = ntzVar.b(j2);
            }
            ntoVar.e = iA;
            noy noyVar = ntoVar.d;
            if (noyVar != null) {
                noyVar.b();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final boolean f(nns nnsVar) {
        ekgb ekgbVarR;
        nou nouVarA = ntv.a(nnsVar, false, (this.b & 2) != 0);
        if (nouVarA != null) {
            ekgbVarR = ekgb.r(nouVarA);
        } else {
            int i = ekgb.d;
            ekgbVarR = ekoe.a;
        }
        this.j = ekgbVarR;
        return nouVarA == null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.noq
    public final long w() {
        return this.A;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final /* synthetic */ List x() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.noq
    public final boolean y() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ntp(nvl nvlVar, int i) {
        this.a = nvlVar;
        this.b = i;
        int i2 = ekgb.d;
        this.j = ekoe.a;
        this.k = (i & 4) != 0 ? 3 : 0;
        this.h = new ntu();
        this.i = new ArrayList();
        this.f = new mfr(16);
        this.g = new ArrayDeque();
        this.c = new mfr(mgy.a);
        this.d = new mfr(6);
        this.e = new mfr();
        this.p = -1;
        this.w = nnu.y;
        this.x = new nto[0];
    }

    @Override // defpackage.nnr
    public final void d() {
    }

    @Override // defpackage.nnr
    public final /* synthetic */ void g() {
    }
}
