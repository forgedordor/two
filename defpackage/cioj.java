package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cioj {
    public final dqsn a;
    public final fcyh b;
    public final fdjx c;
    public final fcsu d;
    public final cogw e;
    public final area f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cioj(dqsn dqsnVar, fcyh fcyhVar, fdjx fdjxVar, fcsu fcsuVar, cogw cogwVar, area areaVar) {
        dqsnVar.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        cogwVar.getClass();
        areaVar.getClass();
        this.a = dqsnVar;
        this.b = fcyhVar;
        this.c = fdjxVar;
        this.d = fcsuVar;
        this.e = cogwVar;
        this.f = areaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Integer c(final ConversationIdType conversationIdType) {
        botb botbVarE = botm.e();
        botbVarE.A("MmsGroupUpgradeDatabaseOperations#getMmsGroupUpgradeRetriesBlocking");
        botbVarE.g(new Function() { // from class: cint
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bopp) obj).at;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        botbVarE.i(new Function() { // from class: cinu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                botl botlVar = (botl) obj;
                botlVar.r(conversationIdType);
                return botlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        botbVarE.y(1);
        ekgb ekgbVarZ = botbVarE.b().z();
        ekgbVarZ.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(ekgbVarZ, 10));
        Iterator<E> it = ekgbVarZ.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((bojh) it.next()).o()));
        }
        return (Integer) fcva.Y(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        cioa cioaVar;
        if (fcxyVar instanceof cioa) {
            cioaVar = (cioa) fcxyVar;
            int i = cioaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cioaVar.c = i - Integer.MIN_VALUE;
            } else {
                cioaVar = new cioa(this, fcxyVar);
            }
        }
        Object objA = cioaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cioaVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.b);
            cinz cinzVar = new cinz(null, this, conversationIdType);
            cioaVar.c = 1;
            objA = fdin.a(fcyhVarA, cinzVar, cioaVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ConversationIdType conversationIdType, String str, String str2, cigb cigbVar, String str3, String str4, alqm alqmVar, SelfIdentityId selfIdentityId, List list, fcxy fcxyVar) throws Throwable {
        cioe cioeVar;
        if (fcxyVar instanceof cioe) {
            cioeVar = (cioe) fcxyVar;
            int i = cioeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cioeVar.c = i - Integer.MIN_VALUE;
            } else {
                cioeVar = new cioe(this, fcxyVar);
            }
        }
        cioe cioeVar2 = cioeVar;
        Object objA = cioeVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cioeVar2.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.b);
            ciod ciodVar = new ciod(null, this, str, str2, selfIdentityId, cigbVar, alqmVar, conversationIdType, str3, list, str4);
            cioeVar2.c = 1;
            objA = fdin.a(fcyhVarA, ciodVar, cioeVar2);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }
}
