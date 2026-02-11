package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akbn extends fcyz implements fdat {
    int a;
    final /* synthetic */ akbq b;
    final /* synthetic */ boolean c;
    final /* synthetic */ List d;
    final /* synthetic */ ConversationIdType e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akbn(fcxy fcxyVar, akbq akbqVar, boolean z, List list, ConversationIdType conversationIdType) {
        super(2, fcxyVar);
        this.b = akbqVar;
        this.c = z;
        this.d = list;
        this.e = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akbn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            cdni cdniVar = (cdni) this.b.e.b();
            this.a = 1;
            obj = cdniVar.a(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    fctl.b(obj);
                    return obj;
                }
                dzub dzubVar = (dzub) this.f;
                fctl.b(obj);
                int iIntValue = ((Number) obj).intValue();
                ((dzuc) this.b.m.b()).f(dzubVar, cdmd.e, null, dzua.SUCCESS);
                return Boolean.valueOf(iIntValue == 1);
            }
            fctl.b(obj);
            if (((Boolean) obj).booleanValue()) {
                if (this.c) {
                    akbq akbqVar = this.b;
                    anvh anvhVar = (anvh) akbqVar.d.b();
                    List list = this.d;
                    this.a = 4;
                    Object objB = anvhVar.b(list, this);
                    if (objB != fcylVar) {
                        return objB;
                    }
                } else {
                    cdmg cdmgVar = (cdmg) this.b.b.b();
                    ConversationIdType conversationIdType = this.e;
                    this.a = 5;
                    Object objB2 = cdmgVar.a.b();
                    objB2.getClass();
                    Object objA = fdin.a(eicg.a((fcyh) objB2), new cdmf(null, cdmgVar, conversationIdType), this);
                    if (objA != fcylVar) {
                        return objA;
                    }
                }
                return fcylVar;
            }
            eksl ekslVar = (eksl) akbq.a.h();
            ekslVar.X(cqnc.S, "ConversationTrustedContactsApi");
            ekslVar.q("Devices not under supervision, conversation is always allowed.");
            return true;
        }
        fctl.b(obj);
        if (((Boolean) obj).booleanValue()) {
            this.a = 2;
            obj = cdmc.a();
            if (obj != fcylVar) {
                if (((Boolean) obj).booleanValue()) {
                }
            }
            return fcylVar;
        }
        eksl ekslVar2 = (eksl) akbq.a.h();
        ekslVar2.X(cqnc.S, "ConversationTrustedContactsApi");
        ekslVar2.q("Devices not under supervision, conversation is always allowed.");
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        akbn akbnVar = new akbn(fcxyVar, this.b, this.c, this.d, this.e);
        akbnVar.f = obj;
        return akbnVar;
    }
}
