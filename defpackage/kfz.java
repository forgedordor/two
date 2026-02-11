package defpackage;

import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kfz implements jvl {
    public final jyq a;
    public final kbi b;
    public final kgc c;
    public final CharSequence d;
    public final jzd e;
    public kgn f;
    public final int g;
    private final String h;
    private final List i;
    private final List j;
    private final kio k;
    private final boolean l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:416:0x0324 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:438:0x0906 */
    /* JADX DEBUG: Type inference failed for r2v95. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02b9 A[PHI: r7
      0x02b9: PHI (r7v16 boolean) = (r7v15 boolean), (r7v15 boolean), (r7v46 boolean) binds: [B:131:0x02af, B:132:0x02b1, B:135:0x02b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x07db  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [kgw] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [jxx] */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [android.text.Spannable, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kfz(String str, jyq jyqVar, List list, List list2, kbi kbiVar, kio kioVar) throws Throwable {
        boolean zBooleanValue;
        Locale locale;
        int i;
        Throwable th;
        Object obj;
        int i2;
        float f;
        long j;
        boolean z;
        long j2;
        boolean z2;
        boolean z3;
        Object jxxVar;
        ?? arrayList;
        String str2;
        float textSize;
        jyq jyqVar2;
        kio kioVar2;
        boolean z4;
        final Spannable spannableString;
        khl khlVarT;
        khl khlVar;
        float fA;
        int i3;
        int length;
        int i4;
        khu khuVarU;
        float f2;
        ArrayList arrayList2;
        int size;
        int i5;
        ArrayList arrayList3;
        int i6;
        jyq jyqVar3;
        kio kioVar3;
        int size2;
        boolean z5;
        int i7;
        khu khuVarU2;
        int size3;
        int i8;
        int size4;
        int i9;
        int i10;
        int i11;
        float f3;
        List list3;
        int i12;
        boolean z6;
        khl khlVar2;
        kio kioVar4;
        int i13;
        List list4;
        this.h = str;
        this.a = jyqVar;
        this.i = list;
        this.j = list2;
        this.b = kbiVar;
        this.k = kioVar;
        kgc kgcVar = new kgc(kioVar.ed());
        this.c = kgcVar;
        if (kga.a(jyqVar)) {
            int i14 = kgi.a;
            zBooleanValue = ((Boolean) kgi.a().a()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.l = zBooleanValue;
        int iD = jyqVar.d();
        kfu kfuVarR = jyqVar.r();
        if (!khm.b(iD, 4)) {
            if (!khm.b(iD, 5)) {
                if (khm.b(iD, 1)) {
                    i = 0;
                } else if (khm.b(iD, 2)) {
                    i = 1;
                } else {
                    if (!khm.b(iD, 3) && !khm.b(iD, Integer.MIN_VALUE)) {
                        throw new IllegalStateException("Invalid TextDirection.");
                    }
                    int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((kfuVarR == null || (locale = kfuVarR.a().a) == null) ? Locale.getDefault() : locale);
                    i = (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) ? 2 : 3;
                }
            }
        }
        this.g = i;
        final fdav fdavVar = new fdav() { // from class: kfy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdav
            public final Object a(Object obj2, Object obj3, Object obj4, Object obj5) {
                int i15 = ((kbw) obj4).a;
                int i16 = ((kbx) obj5).a;
                kfz kfzVar = this.a;
                hsf hsfVarA = kfzVar.b.a((kbj) obj2, (kcc) obj3, i15, i16);
                if (hsfVarA instanceof kcv) {
                    Object obj6 = ((kcv) hsfVarA).a;
                    obj6.getClass();
                    return (Typeface) obj6;
                }
                kgn kgnVar = new kgn(hsfVarA, kfzVar.f);
                kfzVar.f = kgnVar;
                Object obj7 = kgnVar.a;
                obj7.getClass();
                return (Typeface) obj7;
            }
        };
        khw khwVarV = jyqVar.v();
        khwVarV = khwVarV == null ? khw.a : khwVarV;
        kgcVar.setFlags(khwVarV.c ? kgcVar.getFlags() | 128 : kgcVar.getFlags() & (-129));
        int i15 = khwVarV.b;
        if (khv.a(i15, 1)) {
            kgcVar.setFlags(kgcVar.getFlags() | 64);
            kgcVar.setHinting(0);
        } else if (khv.a(i15, 2)) {
            kgcVar.getFlags();
            kgcVar.setHinting(1);
        } else if (khv.a(i15, 3)) {
            kgcVar.getFlags();
            kgcVar.setHinting(0);
        } else {
            kgcVar.getFlags();
        }
        jxx jxxVar2 = jyqVar.b;
        int size5 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size5) {
                th = null;
                obj = null;
                break;
            } else {
                obj = list.get(i16);
                th = null;
                if (((jum) obj).a instanceof jxx) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        long jC = kjl.c(jxxVar2.b);
        if (kjn.b(jC, 4294967296L)) {
            kgcVar.setTextSize(kioVar.em(jxxVar2.b));
        } else if (kjn.b(jC, 8589934592L)) {
            kgcVar.setTextSize(kgcVar.getTextSize() * kjl.a(jxxVar2.b));
        }
        if (kgs.b(jxxVar2)) {
            kbj kbjVar = jxxVar2.f;
            kcc kccVar = jxxVar2.c;
            kccVar = kccVar == null ? kcc.e : kccVar;
            kbw kbwVar = jxxVar2.d;
            kbw kbwVar2 = new kbw(kbwVar != null ? kbwVar.a : 0);
            kbx kbxVar = jxxVar2.e;
            i2 = 2;
            kgcVar.setTypeface((Typeface) fdavVar.a(kbjVar, kccVar, kbwVar2, new kbx(kbxVar != null ? kbxVar.a : 65535)));
        } else {
            i2 = 2;
        }
        kfu kfuVar = jxxVar2.k;
        if (kfuVar != null && !fdbq.f(kfuVar, kft.a())) {
            kfu kfuVar2 = jxxVar2.k;
            ArrayList arrayList4 = new ArrayList(fcva.p(kfuVar2, 10));
            Iterator it = kfuVar2.iterator();
            while (it.hasNext()) {
                arrayList4.add(((kfs) it.next()).a);
            }
            Locale[] localeArr = (Locale[]) arrayList4.toArray(new Locale[0]);
            kgcVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
        }
        String str3 = jxxVar2.g;
        if (str3 != null && !fdbq.f(str3, "")) {
            kgcVar.setFontFeatureSettings(jxxVar2.g);
        }
        kht khtVar = jxxVar2.j;
        if (khtVar != null && !fdbq.f(khtVar, kht.a)) {
            kgcVar.setTextScaleX(kgcVar.getTextScaleX() * jxxVar2.j.b);
            kgcVar.setTextSkewX(kgcVar.getTextSkewX() + jxxVar2.j.c);
        }
        kgcVar.c(jxxVar2.b());
        kgcVar.b(jxxVar2.c(), 9205357640488583168L, jxxVar2.a());
        kgcVar.e(jxxVar2.n);
        kgcVar.f(jxxVar2.m);
        kgcVar.d(jxxVar2.p);
        if (!kjn.b(kjl.c(jxxVar2.h), 4294967296L) || kjl.a(jxxVar2.h) == 0.0f) {
            f = 0.0f;
            if (kjn.b(kjl.c(jxxVar2.h), 8589934592L)) {
                kgcVar.setLetterSpacing(kjl.a(jxxVar2.h));
            }
        } else {
            float textSize2 = kgcVar.getTextSize() * kgcVar.getTextScaleX();
            f = 0.0f;
            float fEm = kioVar.em(jxxVar2.h);
            if (textSize2 != 0.0f) {
                kgcVar.setLetterSpacing(fEm / textSize2);
            }
        }
        long j3 = jxxVar2.h;
        long j4 = jxxVar2.l;
        kgw kgwVar = jxxVar2.i;
        if (obj != null) {
            j = j3;
            if (kjn.b(kjl.c(j), 4294967296L) && kjl.a(j) != f) {
                z = true;
            }
            j2 = ije.h;
            z2 = fcts.a(j4, j2) && !fcts.a(j4, ije.g);
            z3 = kgwVar == null && Float.compare(kgwVar.a, 0.0f) != 0;
            if (!z || z2) {
                jxxVar = new jxx(0L, 0L, null, null, null, null, null, z ? j : kjl.a, true != z3 ? th : kgwVar, null, null, true != z2 ? j2 : j4, null, null, 63103);
            } else if (z3) {
                z3 = true;
                jxxVar = new jxx(0L, 0L, null, null, null, null, null, z ? j : kjl.a, true != z3 ? th : kgwVar, null, null, true != z2 ? j2 : j4, null, null, 63103);
            } else {
                jxxVar = th;
            }
            if (jxxVar == null) {
                int size6 = this.i.size() + 1;
                arrayList = new ArrayList(size6);
                int i17 = 0;
                while (i17 < size6) {
                    arrayList.add(i17 == 0 ? new jum(jxxVar, 0, this.h.length()) : (jum) this.i.get(i17 - 1));
                    i17++;
                }
            } else {
                arrayList = this.i;
            }
            str2 = this.h;
            textSize = this.c.getTextSize();
            jyqVar2 = this.a;
            List list5 = this.j;
            kioVar2 = this.k;
            z4 = this.l;
            kfw kfwVar = kfx.a;
            if (z4 || !lpz.h()) {
                spannableString = str2;
            } else {
                jvt jvtVar = jyqVar2.d;
                CharSequence charSequenceK = lpz.c().k(str2, 0, str2.length(), (((jvtVar == null || jvtVar.b == null) ? th : new juv()) != null && juv.a(i2)) ? 1 : 0);
                charSequenceK.getClass();
                spannableString = charSequenceK;
            }
            if (arrayList.isEmpty() || !list5.isEmpty() || !fdbq.f(jyqVar2.u(), khu.a) || kjl.b(jyqVar2.i()) != 0) {
                spannableString = !(spannableString instanceof Spannable) ? (Spannable) spannableString : new SpannableString(spannableString);
                khlVarT = jyqVar2.t();
                khlVar = khl.b;
                if (fdbq.f(khlVarT, khlVar)) {
                    kgr.g(spannableString, kfx.a, 0, str2.length());
                }
                if (kfx.a(jyqVar2) || jyqVar2.s() != null) {
                    khi khiVarS = jyqVar2.s();
                    khiVarS = khiVarS == null ? khi.a : khiVarS;
                    fA = kgr.a(jyqVar2.i(), textSize, kioVar2);
                    if (Float.isNaN(fA)) {
                        if (spannableString.length() == 0 || fdgn.W(spannableString) == '\n') {
                            i3 = 1;
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                            i3 = 1;
                        }
                        int i18 = length;
                        int i19 = khiVarS.c;
                        i4 = 0;
                        kgr.g(spannableString, new kad(fA, i18, i3 != (i19 & 1) ? 0 : i3, (i19 & 16) > 0 ? i3 : 0, khiVarS.b, khg.b(khiVarS.d, i3)), 0, spannableString.length());
                    }
                    khuVarU = jyqVar2.u();
                    if (khuVarU != null) {
                        int i20 = i4;
                        f2 = textSize;
                        if (!kjl.e(khuVarU.b, kjm.c(i20)) || !kjl.e(khuVarU.c, kjm.c(i20))) {
                            long j5 = khuVarU.b;
                            if (kjl.b(j5) != 0 && kjl.b(khuVarU.c) != 0) {
                                long jC2 = kjl.c(j5);
                                float fEm2 = kjn.b(jC2, 4294967296L) ? kioVar2.em(khuVarU.b) : kjn.b(jC2, 8589934592L) ? kjl.a(khuVarU.b) * f2 : 0.0f;
                                long jC3 = kjl.c(khuVarU.c);
                                kgr.g(spannableString, new LeadingMarginSpan.Standard((int) Math.ceil(fEm2), (int) Math.ceil(kjn.b(jC3, 4294967296L) ? kioVar2.em(khuVarU.c) : kjn.b(jC3, 8589934592L) ? kjl.a(khuVarU.c) * f2 : 0.0f)), 0, spannableString.length());
                            }
                        }
                    } else {
                        f2 = textSize;
                    }
                    arrayList2 = new ArrayList(arrayList.size());
                    size = arrayList.size();
                    for (i5 = 0; i5 < size; i5++) {
                        jum jumVar = (jum) arrayList.get(i5);
                        Object obj2 = jumVar.a;
                        if ((obj2 instanceof jxx) && (kgs.b((jxx) obj2) || ((jxx) jumVar.a).e != null)) {
                            jumVar.getClass();
                            arrayList2.add(jumVar);
                        }
                    }
                    ?? jxxVar3 = (kgs.b(jyqVar2.b) || jyqVar2.p() != null) ? new jxx(0L, 0L, jyqVar2.q(), jyqVar2.o(), jyqVar2.p(), jyqVar2.n(), null, 0L, null, null, null, 0L, null, null, 65475) : th;
                    fdau fdauVar = new fdau() { // from class: kgq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdau
                        public final Object a(Object obj3, Object obj4, Object obj5) {
                            jxx jxxVar4 = (jxx) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            int iIntValue2 = ((Integer) obj5).intValue();
                            kbj kbjVar2 = jxxVar4.f;
                            kcc kccVar2 = jxxVar4.c;
                            if (kccVar2 == null) {
                                kccVar2 = kcc.e;
                            }
                            kbw kbwVar3 = jxxVar4.d;
                            kbw kbwVar4 = new kbw(kbwVar3 != null ? kbwVar3.a : 0);
                            kbx kbxVar2 = jxxVar4.e;
                            spannableString.setSpan(new kak((Typeface) fdavVar.a(kbjVar2, kccVar2, kbwVar4, new kbx(kbxVar2 != null ? kbxVar2.a : 65535))), iIntValue, iIntValue2, 33);
                            return fctx.a;
                        }
                    };
                    if (arrayList2.size() <= 1) {
                        int size7 = arrayList2.size();
                        int i21 = size7 + size7;
                        int[] iArr = new int[i21];
                        int size8 = arrayList2.size();
                        int i22 = 0;
                        jxx jxxVar4 = jxxVar3;
                        while (i22 < size8) {
                            jum jumVar2 = (jum) arrayList2.get(i22);
                            iArr[i22] = jumVar2.b;
                            iArr[i22 + size7] = jumVar2.c;
                            i22++;
                            jxxVar4 = jxxVar4;
                        }
                        jxx jxxVar5 = jxxVar4;
                        if (i21 > 1) {
                            Arrays.sort(iArr);
                        }
                        int iY = fcur.y(iArr);
                        int i23 = 0;
                        while (i23 < i21) {
                            int i24 = iArr[i23];
                            if (i24 != iY) {
                                int size9 = arrayList2.size();
                                i6 = i23;
                                jxx jxxVarB = jxxVar5;
                                int i25 = 0;
                                while (i25 < size9) {
                                    ArrayList arrayList5 = arrayList2;
                                    jum jumVar3 = (jum) arrayList2.get(i25);
                                    jyq jyqVar4 = jyqVar2;
                                    int i26 = jumVar3.b;
                                    kio kioVar5 = kioVar2;
                                    int i27 = jumVar3.c;
                                    if (i26 != i27 && jur.b(iY, i24, i26, i27)) {
                                        jxxVarB = kgr.b(jxxVarB, (jxx) jumVar3.a);
                                    }
                                    i25++;
                                    kioVar2 = kioVar5;
                                    arrayList2 = arrayList5;
                                    jyqVar2 = jyqVar4;
                                }
                                arrayList3 = arrayList2;
                                jyqVar3 = jyqVar2;
                                kioVar3 = kioVar2;
                                if (jxxVarB != null) {
                                    fdauVar.a(jxxVarB, Integer.valueOf(iY), Integer.valueOf(i24));
                                }
                                iY = i24;
                            } else {
                                arrayList3 = arrayList2;
                                i6 = i23;
                                jyqVar3 = jyqVar2;
                                kioVar3 = kioVar2;
                            }
                            i23 = i6 + 1;
                            kioVar2 = kioVar3;
                            arrayList2 = arrayList3;
                            jyqVar2 = jyqVar3;
                        }
                    } else if (!arrayList2.isEmpty()) {
                        fdauVar.a(kgr.b(jxxVar3, (jxx) ((jum) arrayList2.get(0)).a), Integer.valueOf(((jum) arrayList2.get(0)).b), Integer.valueOf(((jum) arrayList2.get(0)).c));
                    }
                    jyq jyqVar5 = jyqVar2;
                    kio kioVar6 = kioVar2;
                    size2 = arrayList.size();
                    z5 = false;
                    i7 = 0;
                    while (i7 < size2) {
                        jum jumVar4 = (jum) arrayList.get(i7);
                        if (jumVar4.a instanceof jxx) {
                            int i28 = jumVar4.b;
                            int i29 = jumVar4.c;
                            if (i28 < 0 || i28 >= spannableString.length() || i29 <= i28 || i29 > spannableString.length()) {
                                i12 = size2;
                                z6 = z5;
                                khlVar2 = khlVar;
                                kioVar4 = kioVar6;
                                i13 = i7;
                                list4 = list5;
                            } else {
                                jxx jxxVar6 = (jxx) jumVar4.a;
                                kgw kgwVar2 = jxxVar6.i;
                                if (kgwVar2 != null) {
                                    kgr.g(spannableString, new jzv(kgwVar2.a), i28, i29);
                                }
                                kgr.d(spannableString, jxxVar6.b(), i28, i29);
                                iiy iiyVarC = jxxVar6.c();
                                float fA2 = jxxVar6.a();
                                if (iiyVarC != null) {
                                    kgr.g(spannableString, new kgv((ikm) iiyVarC, fA2), i28, i29);
                                }
                                khl khlVar3 = jxxVar6.m;
                                if (khlVar3 != null) {
                                    kgr.g(spannableString, new kaj(khlVar3.a(khlVar), khlVar3.a(khl.c)), i28, i29);
                                }
                                kio kioVar7 = kioVar6;
                                kgr.e(spannableString, jxxVar6.b, kioVar7, i28, i29);
                                kioVar4 = kioVar7;
                                String str4 = jxxVar6.g;
                                if (str4 != null) {
                                    kgr.g(spannableString, new jzw(str4), i28, i29);
                                }
                                kht khtVar2 = jxxVar6.j;
                                if (khtVar2 != null) {
                                    kgr.g(spannableString, new ScaleXSpan(khtVar2.b), i28, i29);
                                    kgr.g(spannableString, new kai(khtVar2.c), i28, i29);
                                }
                                kgr.f(spannableString, jxxVar6.k, i28, i29);
                                kgr.c(spannableString, jxxVar6.l, i28, i29);
                                iko ikoVar = jxxVar6.n;
                                if (ikoVar != null) {
                                    z6 = z5;
                                    i12 = size2;
                                    khlVar2 = khlVar;
                                    i13 = i7;
                                    list4 = list5;
                                    kgr.g(spannableString, new kah(ijg.b(ikoVar.b), Float.intBitsToFloat((int) (ikoVar.c >> 32)), Float.intBitsToFloat((int) (ikoVar.c & 4294967295L)), kgs.a(ikoVar.d)), i28, i29);
                                } else {
                                    i12 = size2;
                                    z6 = z5;
                                    i13 = i7;
                                    khlVar2 = khlVar;
                                    list4 = list5;
                                }
                                ina inaVar = jxxVar6.p;
                                if (inaVar != null) {
                                    kgr.g(spannableString, new kgt(inaVar), i28, i29);
                                }
                                jxx jxxVar7 = (jxx) jumVar4.a;
                                if (kjn.b(kjl.c(jxxVar7.h), 4294967296L) || kjn.b(kjl.c(jxxVar7.h), 8589934592L)) {
                                    z6 = true;
                                }
                            }
                        }
                        i7 = i13 + 1;
                        kioVar6 = kioVar4;
                        list5 = list4;
                        size2 = i12;
                        khlVar = khlVar2;
                        z5 = z6;
                    }
                    List list6 = list5;
                    kio kioVar8 = kioVar6;
                    if (z5) {
                        int size10 = arrayList.size();
                        int i30 = 0;
                        while (i30 < size10) {
                            jum jumVar5 = (jum) arrayList.get(i30);
                            jui juiVar = (jui) jumVar5.a;
                            if (juiVar instanceof jxx) {
                                int i31 = jumVar5.b;
                                int i32 = jumVar5.c;
                                if (i31 < 0 || i31 >= spannableString.length() || i32 <= i31 || i32 > spannableString.length()) {
                                    list3 = list6;
                                } else {
                                    long j6 = ((jxx) juiVar).h;
                                    long jC4 = kjl.c(j6);
                                    list3 = list6;
                                    Object kabVar = kjn.b(jC4, 4294967296L) ? new kab(kioVar8.em(j6)) : kjn.b(jC4, 8589934592L) ? new kaa(kjl.a(j6)) : th;
                                    if (kabVar != null) {
                                        kgr.g(spannableString, kabVar, i31, i32);
                                    }
                                }
                            }
                            i30++;
                            list6 = list3;
                        }
                    }
                    List list7 = list6;
                    khuVarU2 = jyqVar5.u();
                    if (khuVarU2 != null) {
                        long jC5 = kjl.c(khuVarU2.b);
                        if (kjn.b(jC5, 4294967296L)) {
                            kioVar8.em(khuVarU2.b);
                        } else if (kjn.b(jC5, 8589934592L)) {
                            kjl.a(khuVarU2.b);
                        }
                    }
                    size3 = arrayList.size();
                    i8 = 0;
                    while (i8 < size3) {
                        Object obj3 = ((jum) arrayList.get(i8)).a;
                        if ((obj3 instanceof jut ? (jut) obj3 : th) != null) {
                            f3 = f2;
                            float fH = kgr.h(f3, kioVar8);
                            float fH2 = kgr.h(f3, kioVar8);
                            float fH3 = kgr.h(f3, kioVar8);
                            if (!Float.isNaN(fH) && !Float.isNaN(fH2) && !Float.isNaN(fH3)) {
                                throw th;
                            }
                        } else {
                            f3 = f2;
                        }
                        i8++;
                        f2 = f3;
                    }
                    size4 = list7.size();
                    i9 = 0;
                    while (i9 < size4) {
                        List list8 = list7;
                        jum jumVar6 = (jum) list8.get(i9);
                        jvp jvpVar = (jvp) jumVar6.a;
                        int i33 = jumVar6.b;
                        int i34 = jumVar6.c;
                        for (Object obj4 : spannableString.getSpans(i33, i34, lqh.class)) {
                            spannableString.removeSpan((lqh) obj4);
                        }
                        float fA3 = kjl.a(jvpVar.a);
                        int iA = kgp.a(jvpVar.a);
                        float fA4 = kjl.a(jvpVar.b);
                        int iA2 = kgp.a(jvpVar.b);
                        float fEe = kioVar8.ee() * kioVar8.ed();
                        int i35 = jvpVar.c;
                        if (jvq.a(i35, 1)) {
                            i10 = i2;
                            i11 = 0;
                        } else {
                            i10 = i2;
                            if (jvq.a(i35, i10)) {
                                i11 = 1;
                            } else if (jvq.a(i35, 3)) {
                                i11 = i10;
                            } else if (jvq.a(i35, 4)) {
                                i11 = 3;
                            } else if (jvq.a(i35, 5)) {
                                i11 = 4;
                            } else if (jvq.a(i35, 6)) {
                                i11 = 5;
                            } else {
                                if (!jvq.a(i35, 7)) {
                                    throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
                                }
                                i11 = 6;
                            }
                        }
                        kgr.g(spannableString, new kaf(fA3, iA, fA4, iA2, fEe, i11), i33, i34);
                        i9++;
                        i2 = i10;
                        list7 = list8;
                    }
                } else {
                    float fA5 = kgr.a(jyqVar2.i(), textSize, kioVar2);
                    if (!Float.isNaN(fA5)) {
                        kgr.g(spannableString, new kac(fA5), 0, spannableString.length());
                    }
                }
                i4 = 0;
                khuVarU = jyqVar2.u();
                if (khuVarU != null) {
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i5 < size) {
                }
                if (kgs.b(jyqVar2.b)) {
                    fdau fdauVar2 = new fdau() { // from class: kgq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdau
                        public final Object a(Object obj32, Object obj42, Object obj5) {
                            jxx jxxVar42 = (jxx) obj32;
                            int iIntValue = ((Integer) obj42).intValue();
                            int iIntValue2 = ((Integer) obj5).intValue();
                            kbj kbjVar2 = jxxVar42.f;
                            kcc kccVar2 = jxxVar42.c;
                            if (kccVar2 == null) {
                                kccVar2 = kcc.e;
                            }
                            kbw kbwVar3 = jxxVar42.d;
                            kbw kbwVar4 = new kbw(kbwVar3 != null ? kbwVar3.a : 0);
                            kbx kbxVar2 = jxxVar42.e;
                            spannableString.setSpan(new kak((Typeface) fdavVar.a(kbjVar2, kccVar2, kbwVar4, new kbx(kbxVar2 != null ? kbxVar2.a : 65535))), iIntValue, iIntValue2, 33);
                            return fctx.a;
                        }
                    };
                    if (arrayList2.size() <= 1) {
                    }
                    jyq jyqVar52 = jyqVar2;
                    kio kioVar62 = kioVar2;
                    size2 = arrayList.size();
                    z5 = false;
                    i7 = 0;
                    while (i7 < size2) {
                    }
                    List list62 = list5;
                    kio kioVar82 = kioVar62;
                    if (z5) {
                    }
                    List list72 = list62;
                    khuVarU2 = jyqVar52.u();
                    if (khuVarU2 != null) {
                    }
                    size3 = arrayList.size();
                    i8 = 0;
                    while (i8 < size3) {
                    }
                    size4 = list72.size();
                    i9 = 0;
                    while (i9 < size4) {
                    }
                }
            }
            this.d = spannableString;
            this.e = new jzd(spannableString, this.c, this.g);
        }
        j = j3;
        z = false;
        j2 = ije.h;
        if (fcts.a(j4, j2)) {
        }
        if (kgwVar == null) {
        }
        if (z) {
            jxxVar = new jxx(0L, 0L, null, null, null, null, null, z ? j : kjl.a, true != z3 ? th : kgwVar, null, null, true != z2 ? j2 : j4, null, null, 63103);
        }
        if (jxxVar == null) {
        }
        str2 = this.h;
        textSize = this.c.getTextSize();
        jyqVar2 = this.a;
        List list52 = this.j;
        kioVar2 = this.k;
        z4 = this.l;
        kfw kfwVar2 = kfx.a;
        if (z4) {
            spannableString = str2;
        }
        if (arrayList.isEmpty()) {
            if (!(spannableString instanceof Spannable)) {
            }
            khlVarT = jyqVar2.t();
            khlVar = khl.b;
            if (fdbq.f(khlVarT, khlVar)) {
            }
            if (kfx.a(jyqVar2)) {
                khi khiVarS2 = jyqVar2.s();
                if (khiVarS2 == null) {
                }
                fA = kgr.a(jyqVar2.i(), textSize, kioVar2);
                if (Float.isNaN(fA)) {
                    i4 = 0;
                }
                khuVarU = jyqVar2.u();
                if (khuVarU != null) {
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                while (i5 < size) {
                }
                if (kgs.b(jyqVar2.b)) {
                }
            }
        }
        this.d = spannableString;
        this.e = new jzd(spannableString, this.c, this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvl
    public final float a() {
        return this.e.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvl
    public final float b() {
        float f;
        jzd jzdVar = this.e;
        if (!Float.isNaN(jzdVar.c)) {
            return jzdVar.c;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(jzdVar.b.getTextLocale());
        CharSequence charSequence = jzdVar.a;
        lineInstance.setText(new jyw(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new Comparator() { // from class: jzc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                fcti fctiVar = (fcti) obj;
                fcti fctiVar2 = (fcti) obj2;
                return (((Number) fctiVar.b).intValue() - ((Number) fctiVar.a).intValue()) - (((Number) fctiVar2.b).intValue() - ((Number) fctiVar2.a).intValue());
            }
        });
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new fcti(Integer.valueOf(i), Integer.valueOf(next)));
            } else {
                fcti fctiVar = (fcti) priorityQueue.peek();
                if (fctiVar != null && ((Number) fctiVar.b).intValue() - ((Number) fctiVar.a).intValue() < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new fcti(Integer.valueOf(i), Integer.valueOf(next)));
                }
            }
            i = next;
        }
        if (priorityQueue.isEmpty()) {
            f = 0.0f;
        } else {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            fcti fctiVar2 = (fcti) it.next();
            float fA = jzdVar.a(((Number) fctiVar2.a).intValue(), ((Number) fctiVar2.b).intValue());
            while (it.hasNext()) {
                fcti fctiVar3 = (fcti) it.next();
                fA = Math.max(fA, jzdVar.a(((Number) fctiVar3.a).intValue(), ((Number) fctiVar3.b).intValue()));
            }
            f = fA;
        }
        jzdVar.c = f;
        return f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jvl
    public final boolean c() {
        kgn kgnVar = this.f;
        if (kgnVar != null && kgnVar.a()) {
            return true;
        }
        if (!this.l && kga.a(this.a)) {
            int i = kgi.a;
            if (((Boolean) kgi.a().a()).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
