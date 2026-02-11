package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class azxx implements azvb {
    public static final azxx a = new azxx();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private azxx() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvb
    public final /* bridge */ /* synthetic */ dqpo a() {
        return azlc.c.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvb
    public final /* synthetic */ dqws b() {
        return azlc.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azvb
    public final /* bridge */ /* synthetic */ dqws c(dqws dqwsVar, List list) {
        azkz azkzVar = (azkz) dqwsVar;
        azjj[] azjjVarArr = (azjj[]) list.toArray(new azjj[0]);
        azkzVar.c((azjj[]) Arrays.copyOf(azjjVarArr, azjjVarArr.length));
        return azkzVar;
    }
}
