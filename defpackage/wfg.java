package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class wfg extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ wfk c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wfg(wfk wfkVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = wfkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wfg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
    
        if (r2.c((defpackage.wfm) r1, r8) != r0) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        wfm wfmVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            ekrw ekrwVarE = wfk.a.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/directsend/imagecompression/DirectSendImageCompressionUiAdapter$setImageCompressionSettingsToOptimized$1", "invokeSuspend", 126, "DirectSendImageCompressionUiAdapter.kt")).q("Setting image compression to OPTIMIZED");
            wfk wfkVar = this.c;
            this.b = 1;
            obj = wfkVar.a(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            obj2 = this.a;
            fctl.b(obj);
            wfmVar = wfm.a;
            if (obj2 != wfmVar) {
                this.c.b();
            }
            wfk wfkVar2 = this.c;
            this.a = null;
            this.b = 3;
        }
        wfm wfmVar2 = (wfm) obj;
        cmfo cmfoVar = (cmfo) this.c.f.b();
        fdap fdapVar = new fdap() { // from class: wff
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj3) {
                cqsy cqsyVar = (cqsy) ((cqsz) obj3).toBuilder();
                cqsyVar.copyOnWrite();
                cqsz cqszVar = (cqsz) cqsyVar.instance;
                cqszVar.b |= 4;
                cqszVar.e = true;
                Object objE = cqtd.a.e();
                objE.getClass();
                int iIntValue = ((Number) objE).intValue();
                cqsyVar.copyOnWrite();
                cqsz cqszVar2 = (cqsz) cqsyVar.instance;
                cqszVar2.b = 1 | cqszVar2.b;
                cqszVar2.c = iIntValue;
                Object objE2 = cqtd.b.e();
                objE2.getClass();
                int iIntValue2 = ((Number) objE2).intValue();
                cqsyVar.copyOnWrite();
                cqsz cqszVar3 = (cqsz) cqsyVar.instance;
                cqszVar3.b |= 2;
                cqszVar3.d = iIntValue2;
                evsn evsnVarBuild = cqsyVar.build();
                evsnVarBuild.getClass();
                return (cqsz) evsnVarBuild;
            }
        };
        this.a = wfmVar2;
        this.b = 2;
        if (cmfoVar.d(fdapVar, this) != fcylVar) {
            obj2 = wfmVar2;
            wfmVar = wfm.a;
            if (obj2 != wfmVar) {
            }
            wfk wfkVar22 = this.c;
            this.a = null;
            this.b = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new wfg(this.c, fcxyVar);
    }
}
