package defpackage;

import com.google.android.apps.messaging.conversation2.bottomcontent.composerow.draft.attachment.RichLocation;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xam extends fcyz implements fdat {
    int a;
    final /* synthetic */ vvw b;
    final /* synthetic */ xax c;
    Object d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xam(fcxy fcxyVar, vvw vvwVar, xax xaxVar) {
        super(2, fcxyVar);
        this.b = vvwVar;
        this.c = xaxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((xam) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v20, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0108 A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objH;
        fhaz fhazVar;
        Object objA;
        vwv vwvVar;
        Object objA2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ekrw ekrwVarF = xax.a.f();
            ekrwVarF.X(eksq.a, "BugleComposeRow2");
            ekrd ekrdVar = (ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendButtonClickHandler$onSendClickWithProcessing$$inlined$withLegacyPropagatingContext$2", "invokeSuspend", 146, "DraftSendButtonClickHandler.kt");
            vvw vvwVar = this.b;
            xax xaxVar = this.c;
            ekrdVar.I("Starting DraftSendButtonClickHandler.onSendClickWithProcessing with %s, %s, %s", vvwVar, null, xaxVar.f);
            this.a = 1;
            objH = xaxVar.h(vvwVar, this);
            if (objH != fcylVar) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    fctl.b(obj);
                    return obj;
                }
                Object obj2 = this.d;
                fhaz fhazVar2 = (fhaz) this.e;
                fctl.b(obj);
                vwvVar = obj2;
                fhazVar = fhazVar2;
                objA2 = obj;
                vvw vvwVarC = vvw.c(this.b, null, (List) objA2, null, false, null, null, false, 0, null, 2045);
                fhaz fhazVar3 = fhazVar;
                xax xaxVar2 = this.c;
                vwk vwkVarA = xaxVar2.e.a(xaxVar2.f);
                this.e = null;
                this.d = null;
                this.a = 4;
                Object objD = xaxVar2.d(vvwVarC, vwvVar, null, fhazVar3, vwkVarA, this);
                return objD != fcylVar ? fcylVar : objD;
            }
            fhazVar = (fhaz) this.e;
            fctl.b(obj);
            objA = obj;
            vwvVar = (vwv) objA;
            if (vwvVar != null) {
                return false;
            }
            xax xaxVar3 = this.c;
            vvw vvwVar2 = this.b;
            this.e = fhazVar;
            this.d = vwvVar;
            this.a = 3;
            objA2 = fdin.a(eicg.a(xaxVar3.b), new xar(null, vvwVar2.b, xaxVar3), this);
            if (objA2 != fcylVar) {
                vvw vvwVarC2 = vvw.c(this.b, null, (List) objA2, null, false, null, null, false, 0, null, 2045);
                fhaz fhazVar32 = fhazVar;
                xax xaxVar22 = this.c;
                vwk vwkVarA2 = xaxVar22.e.a(xaxVar22.f);
                this.e = null;
                this.d = null;
                this.a = 4;
                Object objD2 = xaxVar22.d(vvwVarC2, vwvVar, null, fhazVar32, vwkVarA2, this);
                if (objD2 != fcylVar) {
                }
            }
        }
        fctl.b(obj);
        objH = obj;
        fhazVar = (fhaz) objH;
        List<vvs> list = this.b.b;
        if (!list.isEmpty()) {
            for (vvs vvsVar : list) {
                vvr vvrVar = vvsVar instanceof vvr ? (vvr) vvsVar : null;
                if ((vvrVar != null ? vvrVar.a : null) instanceof RichLocation) {
                    throw new IllegalArgumentException("onSendClickWithProcessing on draft does not support RichLocation");
                }
            }
        }
        xax xaxVar4 = this.c;
        this.e = fhazVar;
        this.a = 2;
        objA = xaxVar4.c.a(this);
        if (objA != fcylVar) {
            vwvVar = (vwv) objA;
            if (vwvVar != null) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        xam xamVar = new xam(fcxyVar, this.b, this.c);
        xamVar.e = obj;
        return xamVar;
    }
}
