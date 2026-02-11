package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class clgg extends fcyz implements fdat {
    int a;
    final /* synthetic */ clgh b;
    final /* synthetic */ MessageCoreData c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public clgg(clgh clghVar, MessageCoreData messageCoreData, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = clghVar;
        this.c = messageCoreData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((clgg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ahqa ahqaVar;
        String strB;
        ekgb ekgbVarR;
        String strAb;
        Integer num;
        Object obj2 = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            MessageCoreData messageCoreData = this.c;
            eyga eygaVarAc = messageCoreData.ac();
            if (eygaVarAc == null) {
                ahqaVar = null;
                if (ahqaVar != null) {
                    clgh clghVar = this.b;
                    ahpw ahpwVar = (ahpw) clghVar.b.b();
                    List<MessagePartCoreData> listM = messageCoreData.M();
                    ArrayList arrayList = new ArrayList();
                    for (MessagePartCoreData messagePartCoreData : listM) {
                        cqmb cqmbVar = (cqmb) clghVar.c.b();
                        emop emopVarA = czeq.a(messagePartCoreData);
                        if (emopVarA.e != 201 || (strAb = messagePartCoreData.ab()) == null || (num = (Integer) cqmbVar.a(strAb).a) == null || num.intValue() <= 0) {
                            ekgbVarR = ekgb.r(emopVarA);
                        } else {
                            emoo emooVar = (emoo) emop.a.createBuilder();
                            empe empeVar = empe.a;
                            emooVar.copyOnWrite();
                            emop emopVar = (emop) emooVar.instance;
                            empeVar.getClass();
                            emopVar.f = empeVar;
                            emopVar.e = BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED;
                            emop emopVar2 = (emop) emooVar.build();
                            int i2 = ekgb.d;
                            ekfw ekfwVar = new ekfw();
                            ekfwVar.h(emopVarA);
                            ekfwVar.j(Collections.nCopies(num.intValue(), emopVar2));
                            ekgbVarR = ekfwVar.g();
                        }
                        ekgbVarR.getClass();
                        fcva.y(arrayList, ekgbVarR);
                    }
                    this.a = 1;
                    Object objA = fdin.a(eicg.a(ahpwVar.a), new ahpv(null, ahpwVar, ahqaVar, arrayList), this);
                    if (objA != obj2) {
                        objA = fctx.a;
                    }
                    if (objA == obj2) {
                        return obj2;
                    }
                }
            } else {
                basd basdVarA = clgb.a(eygaVarAc);
                basd basdVar = true != basd.l(basdVarA) ? null : basdVarA;
                if (basdVar != null) {
                    basd basdVarF = messageCoreData.F();
                    basd basdVar2 = true != basd.l(basdVarF) ? null : basdVarF;
                    if (basdVar2 == null) {
                        eksl ekslVar = (eksl) clgh.a.j();
                        ekrz ekrzVar = ahrb.a;
                        ekslVar.X(ahrb.a, messageCoreData.C().b());
                        ekrz ekrzVar2 = ahrb.c;
                        clfy clfyVarW = messageCoreData.W();
                        if (clfyVarW == null || (strB = clfyVarW.b.b()) == null) {
                            strB = "";
                        }
                        ekslVar.X(ekrzVar2, strB);
                        ekslVar.q("RepliesOnRcsMessageReceivedListener skipping logging for reply without RCS message ID");
                        ahqaVar = null;
                        if (ahqaVar != null) {
                        }
                    } else {
                        long jT = messageCoreData.t();
                        clfy clfyVarW2 = messageCoreData.W();
                        ahqaVar = new ahqa(jT, basdVar2, basdVar, clfyVarW2 != null ? clfyVarW2.b : bary.a, clgb.b(eygaVarAc).k());
                        if (ahqaVar != null) {
                        }
                    }
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new clgg(this.b, this.c, fcxyVar);
    }
}
