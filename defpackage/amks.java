package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.message.internal.CoreBugleMessageId;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class amks extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ amkw d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amks(amkw amkwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = amkwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((amks) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ab  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Object obj2;
        Object objC2;
        Object objC3;
        Object obj3;
        amkw amkwVar;
        MessagesTable.BindData bindData;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            Optional optional = this.d.c;
            if (optional.isEmpty()) {
                return null;
            }
            eiju eijuVarB = ((crkx) optional.get()).b();
            this.c = 1;
            objC = fdxs.c(eijuVarB, this);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                obj2 = this.a;
                fctl.b(obj);
                objC2 = obj;
                objC2.getClass();
                MessagesTable.BindData bindData2 = (MessagesTable.BindData) fcva.Y((List) objC2);
                eiju eijuVarX = this.d.d().x();
                eijuVarX.getClass();
                this.a = obj2;
                this.b = bindData2;
                this.c = 3;
                objC3 = fdxs.c(eijuVarX, this);
                if (objC3 != fcylVar) {
                    obj3 = bindData2;
                    objC3.getClass();
                    bqbg bqbgVar = (bqbg) fcva.Y((List) objC3);
                    if (obj3 != null) {
                        amkwVar = this.d;
                        bindData = (MessagesTable.BindData) obj3;
                        if (amkwVar.e.a(bindData.w())) {
                        }
                    }
                    return null;
                }
                return fcylVar;
            }
            obj3 = this.b;
            obj2 = this.a;
            fctl.b(obj);
            objC3 = obj;
            objC3.getClass();
            bqbg bqbgVar2 = (bqbg) fcva.Y((List) objC3);
            if (obj3 != null && bqbgVar2 != null) {
                amkwVar = this.d;
                bindData = (MessagesTable.BindData) obj3;
                if (amkwVar.e.a(bindData.w())) {
                    int iS = bindData.s();
                    boolean z = iS >= 100 && iS < 118;
                    if ((z && ((crku) obj2).c) || (!z && ((crku) obj2).d)) {
                        String strA = amkwVar.d.a(bindData.w(), z);
                        BugleConversationId bugleConversationId = new BugleConversationId(bindData.D());
                        CoreBugleMessageId coreBugleMessageId = new CoreBugleMessageId(bindData.E(), -1L);
                        bqbgVar2.aA(2, "classification_type");
                        ezah ezahVar = bqbgVar2.c;
                        ezahVar.getClass();
                        return new amkc(strA, bugleConversationId, ezahVar, coreBugleMessageId, bindData.B(), z);
                    }
                }
            }
            return null;
        }
        fctl.b(obj);
        objC = obj;
        obj2 = (crku) objC;
        eiju eijuVarX2 = ((brdp) this.d.i.a()).x();
        eijuVarX2.getClass();
        this.a = obj2;
        this.c = 2;
        objC2 = fdxs.c(eijuVarX2, this);
        if (objC2 != fcylVar) {
            objC2.getClass();
            MessagesTable.BindData bindData22 = (MessagesTable.BindData) fcva.Y((List) objC2);
            eiju eijuVarX3 = this.d.d().x();
            eijuVarX3.getClass();
            this.a = obj2;
            this.b = bindData22;
            this.c = 3;
            objC3 = fdxs.c(eijuVarX3, this);
            if (objC3 != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new amks(this.d, fcxyVar);
    }
}
