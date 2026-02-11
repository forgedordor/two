package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cgzb extends fcyz implements fdap {
    int a;
    final /* synthetic */ cgzi b;
    final /* synthetic */ cgzx c;
    final /* synthetic */ cgxy d;
    final /* synthetic */ byte[] e;
    final /* synthetic */ String f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgzb(cgzi cgziVar, cgzx cgzxVar, cgxy cgxyVar, byte[] bArr, String str, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = cgziVar;
        this.c = cgzxVar;
        this.d = cgxyVar;
        this.e = bArr;
        this.f = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x006b, code lost:
    
        if (defpackage.eicj.a(r0.g, r3, r15) == r10) goto L13;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            cgzi cgziVar = this.b;
            cgziVar.e.a(this.d);
            ekrw ekrwVarH = cgzi.a.h();
            ekrwVarH.X(eksq.a, "BuglePipeline");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager$queue$4", "invokeSuspend", 255, "PwqBackedPipelineManager.kt")).q("Successfully queued pipeline work item");
            return fctx.a;
        }
        ekrw ekrwVarH2 = cgzi.a.h();
        ekrwVarH2.X(eksq.a, "BuglePipeline");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager$queue$4", "invokeSuspend", 243, "PwqBackedPipelineManager.kt")).q("Queuing new pipeline work item");
        cgzi cgziVar2 = this.b;
        cgzx cgzxVar = this.c;
        cgxy cgxyVar = this.d;
        byte[] bArr = this.e;
        String str = this.f;
        this.a = 1;
        cgzv cgzvVar = cgzv.a;
        chaw chawVar = cgziVar2.d;
        if (chawVar.b(cgzxVar, cgxyVar, bArr, str, cgzvVar, ((cogw) chawVar.b.b()).f(), 0L, this) != fcylVar) {
        }
        return fcylVar;
        cgzi cgziVar3 = this.b;
        cgza cgzaVar = new cgza(cgziVar3, this.f, this.c, null);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new cgzb(this.b, this.c, this.d, this.e, this.f, (fcxy) obj).b(fctx.a);
    }
}
