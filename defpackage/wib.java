package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.conversation.draft.EditingData;
import j$.time.Instant;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wib extends fcyz implements fdat {
    int a;
    final /* synthetic */ dltd b;
    final /* synthetic */ wiq c;
    final /* synthetic */ wig d;
    final /* synthetic */ vvl e;
    boolean f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wib(fcxy fcxyVar, dltd dltdVar, wiq wiqVar, wig wigVar, vvl vvlVar) {
        super(2, fcxyVar);
        this.b = dltdVar;
        this.c = wiqVar;
        this.d = wigVar;
        this.e = vvlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wib) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c9, code lost:
    
        if (r0 != r6) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x010b, code lost:
    
        if (r2 != r6) goto L35;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        boolean z;
        whi whiVar;
        boolean z2;
        Object objB;
        vvw vvwVar;
        Object objC;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i != 0) {
            boolean zBooleanValue = false;
            if (i == 1) {
                fctl.b(obj);
                wac wacVar = (wac) obj;
                if (wacVar instanceof vzw) {
                    return false;
                }
                if (!(wacVar instanceof wab)) {
                    throw new fctg();
                }
                boolean zN = ((wab) wacVar).n();
                wiq wiqVar = this.c;
                dltn dltnVar = (dltn) this.b;
                String str = ((vvw) wiqVar.f.a.c()).a;
                boolean zIsEmpty = ((List) wiqVar.h.f.c()).isEmpty();
                this.f = zN;
                this.a = 2;
                objA = wiqVar.k.a(dltnVar, str, zIsEmpty, zN, this);
                if (objA != fcylVar) {
                    z = zN;
                }
            } else {
                if (i != 2) {
                    if (i == 3) {
                        vvw vvwVar2 = (vvw) this.g;
                        fctl.b(obj);
                        vvwVar = vvwVar2;
                        objC = obj;
                        if (!((Boolean) objC).booleanValue()) {
                            ekrw ekrwVarI = wiq.a.i();
                            ekrwVarI.X(eksq.a, "BugleComposeRow2");
                            ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController$hugoDraftAttachmentsController$1$addAttachment$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 435, "DraftAttachmentController.kt")).t("Direct sending after viewer failed %s", vvwVar);
                        }
                        return Boolean.valueOf(zBooleanValue);
                    }
                    if (i != 4) {
                        fctl.b(obj);
                        return obj;
                    }
                    z2 = this.f;
                    whiVar = (whi) this.g;
                    fctl.b(obj);
                    objB = obj;
                    zBooleanValue = ((Boolean) objB).booleanValue();
                    if (zBooleanValue) {
                        this.d.g(((whf) whiVar).b, Boolean.valueOf(z2));
                    }
                    return Boolean.valueOf(zBooleanValue);
                }
                boolean z3 = this.f;
                fctl.b(obj);
                z = z3;
                objA = obj;
            }
            whiVar = (whi) objA;
            if (whiVar instanceof whh) {
                whh whhVar = (whh) whiVar;
                vvwVar = new vvw(whhVar.b, fcva.b(whhVar.a), (String) null, false, (MessageId) null, (EditingData) null, (Instant) null, z, 2, false, 1660);
                wiq wiqVar2 = this.c;
                fcyi fcyiVar = fcyi.a;
                fdjz fdjzVar = fdjz.a;
                fdkf fdkfVarB = fdin.b(wiqVar2.d, eicg.a(fcyiVar), fdjzVar, new wic(null, wiqVar2, vvwVar));
                this.g = vvwVar;
                this.a = 3;
                objC = fdkfVarB.c(this);
            } else {
                z2 = z;
                if (!(whiVar instanceof whf)) {
                    if (!(whiVar instanceof whg)) {
                        throw new fctg();
                    }
                    this.d.g(((whg) whiVar).a, null);
                    return Boolean.valueOf(zBooleanValue);
                }
                wiq wiqVar3 = this.c;
                vvp vvpVar = ((whf) whiVar).a;
                this.g = whiVar;
                this.f = z2;
                this.a = 4;
                objB = wiqVar3.b(vvpVar, this);
            }
        } else {
            fctl.b(obj);
            dltd dltdVar = this.b;
            dltc dltcVarFo = dltdVar.fo();
            if (dltcVarFo instanceof dmbx) {
                dmbu dmbuVar = ((dmbx) dltcVarFo).a;
            }
            wiq wiqVar4 = this.c;
            ((aqgw) wiqVar4.n.b()).a();
            vvs vvsVarA = this.d.a(dltdVar, this.e, true);
            this.a = 5;
            Object objB2 = wiqVar4.b(vvsVarA, this);
            if (objB2 != fcylVar) {
                return objB2;
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        wib wibVar = new wib(fcxyVar, this.b, this.c, this.d, this.e);
        wibVar.g = obj;
        return wibVar;
    }
}
