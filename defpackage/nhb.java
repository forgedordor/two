package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nhb extends nhd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected nhb(mcm mcmVar, int[] iArr, List list) {
        super(mcmVar, iArr);
        ekgb.n(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(List list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            ekfw ekfwVar = (ekfw) list.get(i);
            if (ekfwVar != null) {
                ekfwVar.h(new nha(j, jArr[i]));
            }
        }
    }
}
