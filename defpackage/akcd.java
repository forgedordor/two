package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.VmtTable;
import j$.time.Instant;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akcd {
    private final fcsu a;
    private final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akcd(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final botb c(final botl botlVar, boolean z) {
        botlVar.getClass();
        botb botbVarE = botm.e();
        botbVarE.A("ConversationsSummary");
        botbVarE.i(new Function() { // from class: akbx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return botlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bopp boppVar = botm.c;
        bopq bopqVar = boppVar.a;
        botbVarE.w(bopqVar);
        botbVarE.f(new Function() { // from class: akby
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bopp boppVar2 = (bopp) obj;
                return new bopq[]{boppVar2.a, boppVar2.c, boppVar2.O, boppVar2.g, boppVar2.D, boppVar2.t, boppVar2.k, boppVar2.l, boppVar2.m, boppVar2.n, boppVar2.o, boppVar2.j, boppVar2.L, boppVar2.r, boppVar2.aq, boppVar2.A, boppVar2.R, boppVar2.y};
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.e(new Function() { // from class: akbw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new brao[]{((bran) obj).k};
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bsbo bsboVarE = ParticipantsTable.e();
        bsboVarE.e(new Function() { // from class: akbu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                brzh brzhVar = (brzh) obj;
                return new brzi[]{brzhVar.m, brzhVar.n, brzhVar.h};
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bsbm bsbmVarB = bsboVarE.b();
        brzi brziVar = ParticipantsTable.c.a;
        bran branVar = MessagesTable.c;
        brdrVarD.G(dqts.i(bsbmVarB, brziVar, branVar.c));
        String[] strArr = VmtTable.a;
        bvcy bvcyVar = new bvcy(VmtTable.a);
        bvcyVar.d(new Function() { // from class: akbz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bvcm bvcmVar = (bvcm) obj;
                return new bvcn[]{bvcmVar.a, bvcmVar.c, bvcmVar.b};
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bsje bsjeVarC = PartsTable.c();
        bsjeVarC.e(new Function() { // from class: akca
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new bsgs[]{((bsgr) obj).f};
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bvcx bvcxVarB = bvcyVar.b();
        bvcn bvcnVar = VmtTable.c.a;
        bsgr bsgrVar = PartsTable.d;
        bsjeVarC.G(dqts.i(bvcxVarB, bvcnVar, bsgrVar.a));
        bsjc bsjcVarB = bsjeVarC.b();
        bsgs bsgsVar = bsgrVar.b;
        brao braoVar = branVar.a;
        brdrVarD.G(dqts.i(bsjcVarB, bsgsVar, braoVar));
        botbVarE.G(dqts.i(brdrVarD.b(), braoVar, boppVar.f));
        if (!z) {
            botbVarE.e(new bosy(boppVar.r, false), new bosy(bopqVar, false));
        }
        return botbVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ botb d(botl botlVar) {
        return c(botlVar, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ajlp e(bojh bojhVar) {
        String str;
        String[] strArr = ParticipantsTable.a;
        dqpd[] dqpdVarArrAH = bojhVar.aH("participants", new ParticipantsTable.BindData[0]);
        dqpdVarArrAH.getClass();
        ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) fcur.J(dqpdVarArrAH, 0);
        String[] strArr2 = MessagesTable.a;
        dqpd[] dqpdVarArrAH2 = bojhVar.aH("messages", new MessagesTable.BindData[0]);
        dqpdVarArrAH2.getClass();
        MessagesTable.BindData bindData2 = (MessagesTable.BindData) fcur.J(dqpdVarArrAH2, 0);
        String[] strArr3 = PartsTable.a;
        dqpd[] dqpdVarArrAH3 = bojhVar.aH("parts", new PartsTable.BindData[0]);
        dqpdVarArrAH3.getClass();
        PartsTable.BindData bindData3 = (PartsTable.BindData) fcur.J(dqpdVarArrAH3, 0);
        String[] strArr4 = VmtTable.a;
        dqpd[] dqpdVarArrAH4 = bojhVar.aH("vmt", new VmtTable.BindData[0]);
        dqpdVarArrAH4.getClass();
        VmtTable.BindData bindData4 = (VmtTable.BindData) fcur.J(dqpdVarArrAH4, 0);
        akbt akbtVar = (akbt) this.a.b();
        String strY = bojhVar.Y();
        strY.getClass();
        String strAh = bojhVar.ah();
        if (strAh == null) {
            strAh = "";
        }
        ajlo ajloVarA = akce.a(bojhVar);
        String strO = bindData4 != null ? bindData4.o() : null;
        aonp aonpVarK = bindData4 != null ? bindData4.k() : null;
        String strI = bindData3 != null ? bindData3.I() : null;
        int iS = bindData2 != null ? bindData2.s() : 0;
        String strQ = bindData != null ? bindData.Q() : null;
        String strP = bindData != null ? bindData.P() : null;
        String strO2 = bindData != null ? bindData.O() : null;
        int iK = bojhVar.k();
        String strAc = bojhVar.ac();
        int iS2 = bojhVar.s();
        boolean zAt = bojhVar.at();
        Context context = akbtVar.a;
        if (zAt) {
            ajloVarA.getClass();
            strAh = ((ajtl) ajloVarA).a;
            str = strI;
        } else {
            str = strI;
            if (iS == 210) {
                strAh = context.getString(R.string.conversation_list_snippet_link);
                iS = 210;
            }
        }
        if (zAt) {
            ajloVarA.getClass();
            strAc = ((ajtl) ajloVarA).b;
        }
        boolean zC = bajh.c(zAt, iS);
        String strA = akbtVar.b.a(strP, strQ, strO2);
        boolean zB = bvdi.b(iK);
        boolean zG = byed.g(iS);
        if (!TextUtils.isEmpty(strAh)) {
            strAh = cssf.a(strAh);
            if (((bvur) akbtVar.c.b()).k()) {
                ekgb ekgbVar = baui.a;
                if (iS == 113 || iS == 114) {
                    strAh = context.getString(((bwfx) akbtVar.d.b()).a());
                } else if (!zC) {
                    strAh = context.getString(R.string.mapi_snippet_from_you, strAh);
                } else if (zB && strA != null && !zG) {
                    strAh = context.getString(R.string.mapi_snippet, strA, strAh);
                } else if (zAt) {
                }
            }
        } else if (iS2 == 4) {
            strAh = context.getString(R.string.lighter_empty_snippet_v3, strY);
        } else if (strAc != null) {
            if (TextUtils.isEmpty(strO) || aonpVarK != aonp.VMT_STATUS_COMPLETE) {
                if (str != null) {
                    strAc = str;
                }
                if (zAt) {
                    ajloVarA.getClass();
                    strAc = ((ajtl) ajloVarA).b;
                }
                strO = context.getString(csru.a(strAc));
                strO.getClass();
            } else {
                strO.getClass();
            }
            if (!zC) {
                strAh = context.getString(R.string.mapi_snippet_from_you, strO);
            } else if (zB && strA != null && !zG) {
                strAh = context.getString(R.string.mapi_snippet, strA, strO);
            } else if (!zAt) {
                strAh = strO;
            }
        } else if (TextUtils.isEmpty(strAh)) {
            if (bajh.e(iS)) {
                strAh = context.getString(R.string.mapi_mms_pending_download_default_snippet);
                strAh.getClass();
            } else {
                strAh = context.getString(R.string.mapi_no_message_preview_default_snippet);
                strAh.getClass();
            }
        }
        String str2 = strAh == null ? "" : strAh;
        ajsn ajsnVar = (ajsn) this.b.b();
        ConversationIdType conversationIdTypeC = bojhVar.C();
        conversationIdTypeC.getClass();
        ConversationId conversationIdA = ajsnVar.a(conversationIdTypeC, bojhVar.ab(), bojhVar.an());
        String strY2 = bojhVar.Y();
        strY2.getClass();
        boolean zAp = bojhVar.ap();
        int iQ = bojhVar.q();
        Uri uri = bojhVar.X() != null ? Uri.parse(bojhVar.X()) : null;
        ajlo ajloVarA2 = akce.a(bojhVar);
        Instant instantOfEpochMilli = Instant.ofEpochMilli(bojhVar.x());
        if (instantOfEpochMilli != null) {
            return new ajtk(conversationIdA, strY2, ((ardr) this.c.b()).a() && bojhVar.k() == 2, zAp, str2, iQ, uri, ajloVarA2, instantOfEpochMilli);
        }
        throw new NullPointerException("Null sortTime");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @fcsv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(botl botlVar, fcxy fcxyVar) throws Throwable {
        akcb akcbVar;
        if (fcxyVar instanceof akcb) {
            akcbVar = (akcb) fcxyVar;
            int i = akcbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akcbVar.c = i - Integer.MIN_VALUE;
            } else {
                akcbVar = new akcb(this, fcxyVar);
            }
        }
        Object objC = akcbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akcbVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarX = d(botlVar).b().x();
            eijuVarX.getClass();
            akcbVar.c = 1;
            objC = fdxs.c(eijuVarX, akcbVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ekgb<bojh> ekgbVar = (ekgb) objC;
        ekgbVar.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
        for (bojh bojhVar : ekgbVar) {
            bojhVar.getClass();
            arrayList.add(e(bojhVar));
        }
        return ekfv.a(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, fcxy fcxyVar) throws Throwable {
        akcc akccVar;
        if (fcxyVar instanceof akcc) {
            akccVar = (akcc) fcxyVar;
            int i = akccVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akccVar.c = i - Integer.MIN_VALUE;
            } else {
                akccVar = new akcc(this, fcxyVar);
            }
        }
        Object objC = akccVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akccVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (list.isEmpty()) {
                int i3 = ekgb.d;
                ekgb ekgbVar = ekoe.a;
                ekgbVar.getClass();
                return ekgbVar;
            }
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(barn.b(((ConversationId) it.next()).b()));
            }
            String[] strArr = botm.a;
            botl botlVar = new botl();
            botlVar.u(arrayList);
            botb botbVarC = c(botlVar, true);
            botbVarC.n(new dqxl("CASE $R ELSE -1 END", new Object[]{fcva.aF(fcva.L(list), " ", null, null, new fdap() { // from class: akbv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    fcvv fcvvVar = (fcvv) obj;
                    fcvvVar.getClass();
                    ConversationId conversationId = (ConversationId) fcvvVar.b;
                    return "WHEN " + botm.c.a + " = " + conversationId + " THEN " + fcvvVar.a;
                }
            }, 30)}), "orderBy");
            botbVarC.C(new dqxl("$R", new Object[]{"orderBy"}));
            eiju eijuVarX = botbVarC.b().x();
            eijuVarX.getClass();
            akccVar.c = 1;
            objC = fdxs.c(eijuVarX, akccVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ekgb<bojh> ekgbVar2 = (ekgb) objC;
        ekgbVar2.getClass();
        ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVar2, 10));
        for (bojh bojhVar : ekgbVar2) {
            bojhVar.getClass();
            arrayList2.add(e(bojhVar));
        }
        return ekfv.a(arrayList2);
    }
}
