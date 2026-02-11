package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nwx {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final nxd f;
    public final String[] g;
    public final String h;
    public final String i;
    public final nwx j;
    private final HashMap k;
    private final HashMap l;
    private List m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nwx(String str, String str2, long j, long j2, nxd nxdVar, String[] strArr, String str3, String str4, nwx nwxVar) {
        this.a = str;
        this.b = str2;
        this.i = str4;
        this.f = nxdVar;
        this.g = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        mee.f(str3);
        this.h = str3;
        this.j = nwxVar;
        this.k = new HashMap();
        this.l = new HashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static SpannableStringBuilder i(String str, Map map) {
        if (!map.containsKey(str)) {
            mdt mdtVar = new mdt();
            mdtVar.a = new SpannableStringBuilder();
            map.put(str, mdtVar);
        }
        CharSequence charSequence = ((mdt) map.get(str)).a;
        mee.f(charSequence);
        return (SpannableStringBuilder) charSequence;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        List list = this.m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final nwx b(int i) {
        List list = this.m;
        if (list != null) {
            return (nwx) list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(nwx nwxVar) {
        if (this.m == null) {
            this.m = new ArrayList();
        }
        this.m.add(nwxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(TreeSet treeSet, boolean z) {
        String str = this.a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = "div".equals(str);
        if (z || zEquals || (zEquals2 && this.i != null)) {
            long j = this.d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.m != null) {
            for (int i = 0; i < this.m.size(); i++) {
                nwx nwxVar = (nwx) this.m.get(i);
                boolean z2 = true;
                if (!z && !zEquals) {
                    z2 = false;
                }
                nwxVar.d(treeSet, z2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(long j, String str, List list) {
        String str2;
        String str3 = this.h;
        if (true != "".equals(str3)) {
            str = str3;
        }
        if (h(j) && "div".equals(this.a) && (str2 = this.i) != null) {
            list.add(new Pair(str, str2));
            return;
        }
        for (int i = 0; i < a(); i++) {
            b(i).e(j, str, list);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(long j, Map map, Map map2, String str, Map map3) {
        nwx nwxVar;
        int i;
        nxd nxdVarA;
        int i2;
        Iterator it;
        float f;
        boolean z;
        int i3;
        Map map4 = map;
        if (h(j)) {
            String str2 = this.h;
            String str3 = true != "".equals(str2) ? str2 : str;
            Iterator it2 = this.l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap map5 = this.k;
                int iIntValue = map5.containsKey(str4) ? ((Integer) map5.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    mdt mdtVar = (mdt) map3.get(str4);
                    mee.f(mdtVar);
                    nxb nxbVar = (nxb) map2.get(str3);
                    mee.f(nxbVar);
                    nxd nxdVarA2 = nxc.a(this.f, this.g, map4);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) mdtVar.a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        mdtVar.a = spannableStringBuilder;
                    }
                    if (nxdVarA2 != null) {
                        nwx nwxVar2 = this.j;
                        if (nxdVarA2.a() != -1) {
                            spannableStringBuilder.setSpan(new StyleSpan(nxdVarA2.a()), iIntValue, iIntValue2, 33);
                        }
                        if (nxdVarA2.f == 1) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, 33);
                        }
                        if (nxdVarA2.g == 1) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, 33);
                        }
                        if (nxdVarA2.c) {
                            if (!nxdVarA2.c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            meb.a(spannableStringBuilder, new ForegroundColorSpan(nxdVarA2.b), iIntValue, iIntValue2);
                        }
                        if (nxdVarA2.e) {
                            if (!nxdVarA2.e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            meb.a(spannableStringBuilder, new BackgroundColorSpan(nxdVarA2.d), iIntValue, iIntValue2);
                        }
                        if (nxdVarA2.a != null) {
                            meb.a(spannableStringBuilder, new TypefaceSpan(nxdVarA2.a), iIntValue, iIntValue2);
                        }
                        nww nwwVar = nxdVarA2.r;
                        if (nwwVar != null) {
                            int i4 = nwwVar.f;
                            if (i4 == -1) {
                                int i5 = nxbVar.j;
                                i4 = (i5 == 2 || i5 == 1) ? 3 : 1;
                                i3 = 1;
                            } else {
                                i3 = nwwVar.g;
                            }
                            int i6 = nwwVar.h;
                            if (i6 == -2) {
                                i6 = 1;
                            }
                            meb.a(spannableStringBuilder, new mec(i4, i3, i6), iIntValue, iIntValue2);
                        }
                        int i7 = nxdVarA2.m;
                        if (i7 == 2) {
                            while (true) {
                                if (nwxVar2 == null) {
                                    nwxVar2 = null;
                                    break;
                                }
                                nxd nxdVarA3 = nxc.a(nwxVar2.f, nwxVar2.g, map4);
                                if (nxdVarA3 != null && nxdVarA3.m == 1) {
                                    break;
                                } else {
                                    nwxVar2 = nwxVar2.j;
                                }
                            }
                            if (nwxVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(nwxVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        nwxVar = null;
                                        break;
                                    }
                                    nwx nwxVar3 = (nwx) arrayDeque.pop();
                                    nxd nxdVarA4 = nxc.a(nwxVar3.f, nwxVar3.g, map4);
                                    if (nxdVarA4 != null && nxdVarA4.m == 3) {
                                        nwxVar = nwxVar3;
                                        break;
                                    }
                                    for (int iA = nwxVar3.a() - 1; iA >= 0; iA--) {
                                        arrayDeque.push(nwxVar3.b(iA));
                                    }
                                }
                                if (nwxVar != null) {
                                    if (nwxVar.a() == 1) {
                                        i = 0;
                                        if (nwxVar.b(0).b != null) {
                                            String str5 = nwxVar.b(0).b;
                                            String str6 = mgb.a;
                                            nxd nxdVarA5 = nxc.a(nwxVar.f, nwxVar.g, map4);
                                            int i8 = nxdVarA5 != null ? nxdVarA5.n : -1;
                                            if (i8 == -1 && (nxdVarA = nxc.a(nwxVar2.f, nwxVar2.g, map4)) != null) {
                                                i8 = nxdVarA.n;
                                            }
                                            spannableStringBuilder.setSpan(new mea(str5, i8), iIntValue, iIntValue2, 33);
                                        }
                                    } else {
                                        i = 0;
                                    }
                                    mff.e("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                }
                                if (nxdVarA2.q == 1) {
                                    meb.a(spannableStringBuilder, new mdy(), iIntValue, iIntValue2);
                                }
                                i2 = nxdVarA2.j;
                                float f2 = 100.0f;
                                if (i2 == 1) {
                                    if (i2 == 2) {
                                        it = it2;
                                        f = 100.0f;
                                        meb.a(spannableStringBuilder, new RelativeSizeSpan(nxdVarA2.k), iIntValue, iIntValue2);
                                    } else if (i2 != 3) {
                                        it = it2;
                                        f = 100.0f;
                                    } else {
                                        float sizeChange = nxdVarA2.k / 100.0f;
                                        RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                                        int length = relativeSizeSpanArr.length;
                                        while (i < length) {
                                            float f3 = f2;
                                            RelativeSizeSpan relativeSizeSpan = relativeSizeSpanArr[i];
                                            Iterator it3 = it2;
                                            if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= iIntValue2) {
                                                sizeChange *= relativeSizeSpan.getSizeChange();
                                            }
                                            meb.b(spannableStringBuilder, relativeSizeSpan, iIntValue, iIntValue2);
                                            i++;
                                            f2 = f3;
                                            it2 = it3;
                                        }
                                        it = it2;
                                        f = f2;
                                        spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                                    }
                                    z = true;
                                } else {
                                    it = it2;
                                    f = 100.0f;
                                    z = true;
                                    meb.a(spannableStringBuilder, new AbsoluteSizeSpan((int) nxdVarA2.k, true), iIntValue, iIntValue2);
                                }
                                if ("p".equals(this.a)) {
                                    float f4 = nxdVarA2.s;
                                    if (f4 != Float.MAX_VALUE) {
                                        mdtVar.k = (f4 * (-90.0f)) / f;
                                    }
                                    Layout.Alignment alignment = nxdVarA2.o;
                                    if (alignment != null) {
                                        mdtVar.c = alignment;
                                    }
                                    Layout.Alignment alignment2 = nxdVarA2.p;
                                    if (alignment2 != null) {
                                        mdtVar.d = alignment2;
                                    }
                                }
                                it2 = it;
                            }
                        } else if (i7 == 3 || i7 == 4) {
                            spannableStringBuilder.setSpan(new nwv(), iIntValue, iIntValue2, 33);
                        }
                        i = 0;
                        if (nxdVarA2.q == 1) {
                        }
                        i2 = nxdVarA2.j;
                        float f22 = 100.0f;
                        if (i2 == 1) {
                        }
                        if ("p".equals(this.a)) {
                        }
                        it2 = it;
                    } else {
                        continue;
                    }
                }
            }
            int i9 = 0;
            while (i9 < a()) {
                b(i9).f(j, map4, map2, str3, map3);
                i9++;
                map4 = map;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(long j, boolean z, String str, Map map) {
        long j2;
        boolean z2;
        HashMap map2 = this.k;
        map2.clear();
        HashMap map3 = this.l;
        map3.clear();
        String str2 = this.a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.h;
        String str4 = true != "".equals(str3) ? str3 : str;
        if (this.c && z) {
            SpannableStringBuilder spannableStringBuilderI = i(str4, map);
            String str5 = this.b;
            mee.f(str5);
            spannableStringBuilderI.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z) {
            i(str4, map).append('\n');
            return;
        }
        if (h(j)) {
            for (Map.Entry entry : map.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((mdt) entry.getValue()).a;
                mee.f(charSequence);
                map2.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i = 0; i < a(); i++) {
                nwx nwxVarB = b(i);
                if (z || zEquals) {
                    j2 = j;
                    z2 = true;
                } else {
                    j2 = j;
                    z2 = false;
                }
                nwxVarB.g(j2, z2, str4, map);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderI2 = i(str4, map);
                int length = spannableStringBuilderI2.length();
                do {
                    length--;
                    if (length < 0) {
                        break;
                    }
                } while (spannableStringBuilderI2.charAt(length) == ' ');
                if (length >= 0 && spannableStringBuilderI2.charAt(length) != '\n') {
                    spannableStringBuilderI2.append('\n');
                }
            }
            for (Map.Entry entry2 : map.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((mdt) entry2.getValue()).a;
                mee.f(charSequence2);
                map3.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h(long j) {
        long j2 = this.d;
        if (j2 == -9223372036854775807L) {
            if (this.e == -9223372036854775807L) {
                return true;
            }
            j2 = -9223372036854775807L;
        }
        if (j2 <= j && this.e == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= this.e) {
            return j2 <= j && j < this.e;
        }
        return true;
    }
}
