package defpackage;

import com.google.android.ims.rcsservice.chatsession.message.ChatMessage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwes implements auiw {
    private final alrj a;
    private final bwem b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwes(alrj alrjVar, bwem bwemVar) {
        alrjVar.getClass();
        this.a = alrjVar;
        this.b = bwemVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.auiw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(basd basdVar, efnd efndVar, eyga eygaVar, asrg asrgVar, aubq aubqVar, fcxy fcxyVar) throws Throwable {
        bwer bwerVar;
        if (fcxyVar instanceof bwer) {
            bwerVar = (bwer) fcxyVar;
            int i = bwerVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwerVar.c = i - Integer.MIN_VALUE;
            } else {
                bwerVar = new bwer(this, fcxyVar);
            }
        }
        Object objC = bwerVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwerVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarA = this.b.a(basdVar, aubqVar, this.a.z(asrgVar), ((efmy) efndVar).a.I(), ((efmy) efndVar).b.toString(), elss.UNKNOWN, eygaVar, asrgVar.d());
                bwerVar.c = 1;
                objC = fdxs.c(eijuVarA, bwerVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            aubt aubtVarA = ataj.a((ChatMessage) objC);
            aubtVarA.getClass();
            eyfy eyfyVar = (eyfy) eyga.a.createBuilder();
            eyfyVar.getClass();
            return new auiv(aubtVarA, eygb.b(eyfyVar));
        } catch (IllegalStateException e) {
            throw new cmph(e);
        }
    }
}
