package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wom extends fcyz implements fdat {
    int a;
    final /* synthetic */ wor b;
    final /* synthetic */ vvr c;
    final /* synthetic */ boolean d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wom(fcxy fcxyVar, wor worVar, vvr vvrVar, boolean z) {
        super(2, fcxyVar);
        this.b = worVar;
        this.c = vvrVar;
        this.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wom) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008c, code lost:
    
        if (r8.c(r1) == r0) goto L25;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i != 0) {
            fctl.b(obj);
            if (i != 1) {
                if (i == 2) {
                    return obj;
                }
            }
            return this.c;
        }
        fctl.b(obj);
        wor worVar = this.b;
        this.a = 1;
        obj = worVar.d.a() ? worVar.h(this) : false;
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) obj).booleanValue()) {
            ekrw ekrwVarH = wor.a.h();
            ekrwVarH.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl$process$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 75, "DraftAttachmentPostProcessorImpl.kt")).q("Starting processed attachments sending preparation.");
            wor worVar2 = this.b;
            vvr vvrVar = this.c;
            boolean z = this.d;
            this.a = 2;
            Object objG = worVar2.g(vvrVar, z, this);
            if (objG != fcylVar) {
                return objG;
            }
        } else {
            ekrw ekrwVarG = wor.a.g();
            ekrwVarG.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl$process$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 81, "DraftAttachmentPostProcessorImpl.kt")).q("Processed attachment doesn't meet early sending preparation criteria.");
            wor worVar3 = this.b;
            vvr vvrVar2 = this.c;
            this.a = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        wom womVar = new wom(fcxyVar, this.b, this.c, this.d);
        womVar.e = obj;
        return womVar;
    }
}
