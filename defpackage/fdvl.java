package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdvl implements fduj {
    private final fduj a;
    private final fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdvl(fduj fdujVar, fdat fdatVar) {
        this.a = fdujVar;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fduj, defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdvk fdvkVar;
        if (fcxyVar instanceof fdvk) {
            fdvkVar = (fdvk) fcxyVar;
            int i = fdvkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdvkVar.c = i - Integer.MIN_VALUE;
            } else {
                fdvkVar = new fdvk(this, fcxyVar);
            }
        }
        Object obj = fdvkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdvkVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fduj fdujVar = this.a;
            fdvj fdvjVar = new fdvj(fdpmVar, this.b);
            fdvkVar.c = 1;
            if (fdujVar.a(fdvjVar, fdvkVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        throw new fcta();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fduj
    public final List d() {
        return this.a.d();
    }
}
