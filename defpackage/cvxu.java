package defpackage;

import com.google.android.apps.messaging.shared.datamodel.etouffee.info.DetailsPageE2eeInfoRequest;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvxu extends fcyz implements fdat {
    int a;
    final /* synthetic */ cvxv b;
    final /* synthetic */ DetailsPageE2eeInfoRequest c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvxu(fcxy fcxyVar, cvxv cvxvVar, DetailsPageE2eeInfoRequest detailsPageE2eeInfoRequest) {
        super(2, fcxyVar);
        this.b = cvxvVar;
        this.c = detailsPageE2eeInfoRequest;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cvxu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0005 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r8 != r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
    
        if (r8 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0092, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [egyi] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.a;
        try {
        } catch (Exception e) {
            ekrw ekrwVarJ = cvxv.a.j();
            ekrwVarJ.X(eksq.a, "BugleCdp");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/ui/conversation/details/encryption/e2eestatus/E2eeStatusUiAdapterImpl$getE2eeInfo$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 222, "E2eeStatusUiAdapterImpl.kt")).q("Failed to retrieve E2eeInfo as future");
            if (!(e instanceof IllegalStateException) && !(e instanceof bwuw) && !(e instanceof ExecutionException)) {
                throw e;
            }
            eoqt eoqtVarG = r1.a().g();
            eoqtVarG.getClass();
            this.d = null;
            this.a = 2;
            obj = fdxs.c(eoqtVarG, this);
        }
        if (r1 == 0) {
            fctl.b(obj);
            cvxv cvxvVar = this.b;
            egyi egyiVarA = ((bwuv) cvxvVar.f.b()).a(this.c);
            ListenableFuture listenableFutureA = cvxvVar.e.a(egyiVarA, egzr.DONT_CARE);
            listenableFutureA.getClass();
            this.d = egyiVarA;
            this.a = 1;
            obj = fdxs.c(listenableFutureA, this);
            r1 = egyiVarA;
        } else {
            if (r1 != 1) {
                fctl.b(obj);
                return ((egyh) obj).d();
            }
            egyi egyiVar = (egyi) this.d;
            fctl.b(obj);
            r1 = egyiVar;
        }
        return (bwur) obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cvxu cvxuVar = new cvxu(fcxyVar, this.b, this.c);
        cvxuVar.d = obj;
        return cvxuVar;
    }
}
