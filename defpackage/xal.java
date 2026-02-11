package defpackage;

import com.google.android.apps.messaging.conversation2.bottomcontent.composerow.draft.attachment.RichLocation;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.conversation.draft.EditingData;
import j$.time.Instant;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xal extends fcyz implements fdat {
    int a;
    final /* synthetic */ vvs b;
    final /* synthetic */ xax c;
    Object d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xal(fcxy fcxyVar, vvs vvsVar, xax xaxVar) {
        super(2, fcxyVar);
        this.b = vvsVar;
        this.c = xaxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((xal) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v21, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0154 A[RETURN] */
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
        fhaz fhazVar2;
        vwv vwvVar2;
        vvr vvrVar;
        dltd dltdVar;
        vvw vvwVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ekrw ekrwVarF = xax.a.f();
            ekrwVarF.X(eksq.a, "BugleComposeRow2");
            ekrd ekrdVar = (ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendButtonClickHandler$onSendClickWithProcessing$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 100, "DraftSendButtonClickHandler.kt");
            vvs vvsVar = this.b;
            xax xaxVar = this.c;
            ekrdVar.D("Starting DraftSendButtonClickHandler.onSendClickWithProcessing with %s, %s", vvsVar, xaxVar.f);
            vvw vvwVar2 = new vvw((String) null, fcva.b(vvsVar), (String) null, false, (MessageId) null, (EditingData) null, (Instant) null, false, 0, false, 2045);
            this.a = 1;
            objH = xaxVar.h(vvwVar2, this);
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
                fhaz fhazVar3 = (fhaz) this.e;
                fctl.b(obj);
                fhazVar2 = fhazVar3;
                objA2 = obj;
                vwvVar2 = obj2;
                vvrVar = (vvr) objA2;
                dltdVar = vvrVar.a;
                if ((dltdVar instanceof RichLocation) || vwvVar2.i().d) {
                    vvwVar = new vvw((String) null, fcva.b(vvrVar), (String) null, false, (MessageId) null, (EditingData) null, (Instant) null, false, 0, false, 2045);
                } else {
                    ekrw ekrwVarG = xax.a.g();
                    ekrwVarG.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendButtonClickHandler$onSendClickWithProcessing$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 124, "DraftSendButtonClickHandler.kt")).q("onSendClickWithProcessing using text fallback for rich location");
                    vvwVar = new vvw(((RichLocation) dltdVar).a, (List) null, (String) null, false, (MessageId) null, (EditingData) null, (Instant) null, false, 0, false, 2046);
                }
                vwv vwvVar3 = vwvVar2;
                xax xaxVar2 = this.c;
                vwk vwkVarA = xaxVar2.e.a(xaxVar2.f);
                this.e = null;
                this.d = null;
                this.a = 4;
                Object objD = xaxVar2.d(vvwVar, vwvVar3, null, fhazVar2, vwkVarA, this);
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
            vvs vvsVar2 = this.b;
            this.e = fhazVar;
            this.d = vwvVar;
            this.a = 3;
            if (vvsVar2 instanceof vvp) {
                ekrw ekrwVarG2 = xax.a.g();
                ekrwVarG2.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarG2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendButtonClickHandler", "processAttachment", 195, "DraftSendButtonClickHandler.kt")).t("DraftSendButtonClickHandler processing %s", vvsVar2);
                objA2 = xaxVar3.g.a((vvp) vvsVar2, this);
            } else {
                if (!(vvsVar2 instanceof vvr)) {
                    throw new fctg();
                }
                objA2 = (vvr) vvsVar2;
            }
            if (objA2 != fcylVar) {
                fhazVar2 = fhazVar;
                vwvVar2 = vwvVar;
                vvrVar = (vvr) objA2;
                dltdVar = vvrVar.a;
                if (dltdVar instanceof RichLocation) {
                    vvwVar = new vvw((String) null, fcva.b(vvrVar), (String) null, false, (MessageId) null, (EditingData) null, (Instant) null, false, 0, false, 2045);
                    vwv vwvVar32 = vwvVar2;
                    xax xaxVar22 = this.c;
                    vwk vwkVarA2 = xaxVar22.e.a(xaxVar22.f);
                    this.e = null;
                    this.d = null;
                    this.a = 4;
                    Object objD2 = xaxVar22.d(vvwVar, vwvVar32, null, fhazVar2, vwkVarA2, this);
                    if (objD2 != fcylVar) {
                    }
                }
            }
        }
        fctl.b(obj);
        objH = obj;
        xax xaxVar4 = this.c;
        fhazVar = (fhaz) objH;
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
        xal xalVar = new xal(fcxyVar, this.b, this.c);
        xalVar.e = obj;
        return xalVar;
    }
}
