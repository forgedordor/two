package defpackage;

import java.util.Random;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class aimm extends aimh {
    private final ejxr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aimm(ejxr ejxrVar) {
        this.a = ejxrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aimh
    public final boolean a(aiol aiolVar) {
        double dNextDouble = ((Random) this.a.get()).nextDouble();
        aiov aiovVar = aiolVar.c;
        if (aiovVar == null) {
            aiovVar = aiov.a;
        }
        return dNextDouble < aiovVar.c;
    }
}
