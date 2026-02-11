package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class azxw implements azvb {
    public static final azxw a = new azxw();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private azxw() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvb
    public final /* bridge */ /* synthetic */ dqpo a() {
        return azgl.c.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvb
    public final /* synthetic */ dqws b() {
        String[] strArr = azgl.a;
        return new azgi(azgl.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvb
    public final /* bridge */ /* synthetic */ dqws c(dqws dqwsVar, List list) {
        azgi azgiVar = (azgi) dqwsVar;
        azfw[] azfwVarArr = (azfw[]) list.toArray(new azfw[0]);
        azfw[] azfwVarArr2 = (azfw[]) Arrays.copyOf(azfwVarArr, azfwVarArr.length);
        int iA = azgl.b().a();
        Integer.valueOf(iA).getClass();
        for (azfw azfwVar : azfwVarArr2) {
            if (((Integer) azgl.b.getOrDefault(azfwVar.toString(), -1)).intValue() > iA) {
                dqru.x("columnReference.toString()", iA);
            }
        }
        azgiVar.m(azfwVarArr2);
        return azgiVar;
    }
}
