package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class crwa extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ crwb c;
    final /* synthetic */ MessageCoreData d;
    final /* synthetic */ ParticipantsTable.BindData e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crwa(crwb crwbVar, MessageCoreData messageCoreData, ParticipantsTable.BindData bindData, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = crwbVar;
        this.d = messageCoreData;
        this.e = bindData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crwa) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if (defpackage.fdbq.f(r5.as(), r6) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x013a, code lost:
    
        if (r7.c(r8, r10, r11, r13) != r0) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d5  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        alqm alqmVar;
        Optional optionalG;
        Object obj2;
        crwh crwhVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarE = ((aofc) this.c.d.b()).e(this.d.v());
            this.b = 1;
            obj = fdxs.c(eijuVarE, this);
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
            Object obj3 = this.a;
            fctl.b(obj);
            obj2 = obj3;
            crwb crwbVar = this.c;
            MessageCoreData messageCoreData = this.d;
            crwhVar = (crwh) obj;
            crwi crwiVarA = !crwb.c(messageCoreData, (String) obj2) ? ((crvm) crwbVar.b.b()).a(crxh.UNSUBSCRIBE) : ((crvm) crwbVar.b.b()).a(crxh.SUBSCRIBE);
            if (crwhVar != null) {
                crwi crwiVar = crwhVar.c;
                crwi crwiVar2 = crwi.UNSUBSCRIBE_SENT;
                if (crwiVarA == crwiVar2 ? fcwm.d(crwiVar2, crwi.UNSUBSCRIBE_CONFIRMED).contains(crwiVar) : fcwm.d(crwi.SUBSCRIBE_SENT, crwi.SUBSCRIBE_CONFIRMED).contains(crwiVar)) {
                    ((byeb) crwbVar.a.b()).c(messageCoreData.A(), crwiVarA, bbbe.d(this.e));
                }
                return fctx.a;
            }
            crwr crwrVar = (crwr) crwbVar.c.b();
            String strR = this.e.R();
            strR.getClass();
            long j = Long.parseLong(strR);
            crws crwsVar = crws.HIDE;
            this.a = null;
            this.b = 3;
        }
        obj.getClass();
        aoer aoerVar = (aoer) fdct.b((Optional) obj);
        Optional optionalO = aoerVar != null ? aoerVar.o() : null;
        String str = (optionalO == null || (alqmVar = (alqm) fdct.b(optionalO)) == null || (optionalG = alqmVar.g()) == null) ? null : (String) fdct.b(optionalG);
        crwb crwbVar2 = this.c;
        MessageCoreData messageCoreData2 = this.d;
        if (!crwb.c(messageCoreData2, str)) {
            Map map = crvy.a;
            String str2 = (String) crvy.a.get(str);
            if (str2 != null) {
            }
            return fctx.a;
        }
        crwr crwrVar2 = (crwr) crwbVar2.c.b();
        String strR2 = this.e.R();
        strR2.getClass();
        long j2 = Long.parseLong(strR2);
        this.a = str;
        this.b = 2;
        obj = crwrVar2.b(j2, this);
        obj2 = str;
        if (obj != fcylVar) {
            crwb crwbVar3 = this.c;
            MessageCoreData messageCoreData3 = this.d;
            crwhVar = (crwh) obj;
            crwi crwiVarA2 = !crwb.c(messageCoreData3, (String) obj2) ? ((crvm) crwbVar3.b.b()).a(crxh.UNSUBSCRIBE) : ((crvm) crwbVar3.b.b()).a(crxh.SUBSCRIBE);
            if (crwhVar != null) {
            }
            crwr crwrVar3 = (crwr) crwbVar3.c.b();
            String strR3 = this.e.R();
            strR3.getClass();
            long j3 = Long.parseLong(strR3);
            crws crwsVar2 = crws.HIDE;
            this.a = null;
            this.b = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new crwa(this.c, this.d, this.e, fcxyVar);
    }
}
