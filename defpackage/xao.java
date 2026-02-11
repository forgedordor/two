package defpackage;

import com.google.android.apps.messaging.conversation2.bottomcontent.composerow.draft.attachment.RichLocation;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xao extends fcyz implements fdat {
    int a;
    final /* synthetic */ vvw b;
    final /* synthetic */ vto c;
    final /* synthetic */ xax d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xao(fcxy fcxyVar, vvw vvwVar, vto vtoVar, xax xaxVar) {
        super(2, fcxyVar);
        this.b = vvwVar;
        this.c = vtoVar;
        this.d = xaxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((xao) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fhaz fhazVar;
        vwv vwvVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ekrw ekrwVarF = xax.a.f();
            ekrwVarF.X(eksq.a, "BugleComposeRow2");
            ekrd ekrdVar = (ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendButtonClickHandler$onSendClickWithoutProcessing$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 66, "DraftSendButtonClickHandler.kt");
            vvw vvwVar = this.b;
            vto vtoVar = this.c;
            xax xaxVar = this.d;
            ekrdVar.I("Starting DraftSendButtonClickHandler.onSendClickWithoutProcessing with %s, %s, %s", vvwVar, vtoVar, xaxVar.f);
            this.a = 1;
            obj = xaxVar.h(vvwVar, this);
            if (obj != fcylVar) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                return obj;
            }
            fhaz fhazVar2 = (fhaz) this.e;
            fctl.b(obj);
            fhazVar = fhazVar2;
            vwvVar = (vwv) obj;
            if (vwvVar != null) {
                return false;
            }
            xax xaxVar2 = this.d;
            vvw vvwVar2 = this.b;
            vto vtoVar2 = this.c;
            vwk vwkVarA = xaxVar2.e.a(xaxVar2.f);
            this.e = null;
            this.a = 3;
            Object objD = xaxVar2.d(vvwVar2, vwvVar, vtoVar2, fhazVar, vwkVarA, this);
            return objD == fcylVar ? fcylVar : objD;
        }
        fctl.b(obj);
        fhaz fhazVar3 = (fhaz) obj;
        List<vvs> list = this.b.b;
        if (!list.isEmpty()) {
            for (vvs vvsVar : list) {
                vvr vvrVar = vvsVar instanceof vvr ? (vvr) vvsVar : null;
                if ((vvrVar != null ? vvrVar.a : null) instanceof RichLocation) {
                    throw new IllegalArgumentException("onSendClickWithoutProcessing on draft does not support RichLocation");
                }
            }
        }
        xax xaxVar3 = this.d;
        this.e = fhazVar3;
        this.a = 2;
        Object objA = xaxVar3.c.a(this);
        if (objA != fcylVar) {
            fhazVar = fhazVar3;
            obj = objA;
            vwvVar = (vwv) obj;
            if (vwvVar != null) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        xao xaoVar = new xao(fcxyVar, this.b, this.c, this.d);
        xaoVar.e = obj;
        return xaoVar;
    }
}
