package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agmk implements creo {
    private final fcyh a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agmk(fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        this.a = fcyhVar;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.creo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(final MessageIdType messageIdType, boolean z, fcxy fcxyVar) throws Throwable {
        agmi agmiVar;
        if (fcxyVar instanceof agmi) {
            agmiVar = (agmi) fcxyVar;
            int i = agmiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agmiVar.d = i - Integer.MIN_VALUE;
            } else {
                agmiVar = new agmi(this, fcxyVar);
            }
        }
        Object objC = agmiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = agmiVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (!crbf.g()) {
                return true;
            }
            eiju eijuVarB = ((crkx) this.b.b()).b();
            agmiVar.e = messageIdType;
            agmiVar.a = z;
            agmiVar.d = 1;
            objC = fdxs.c(eijuVarB, agmiVar);
            if (objC != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return objC;
        }
        z = agmiVar.a;
        messageIdType = agmiVar.e;
        fctl.b(objC);
        objC.getClass();
        if (!((crku) objC).c) {
            return true;
        }
        if (!z) {
            return false;
        }
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("shouldFilterFuture");
        brdrVarD.f(new Function() { // from class: agmf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bran) obj).c;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brdrVarD.h(new Function() { // from class: agmg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                brec brecVar = (brec) obj;
                brecVar.p(messageIdType);
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brdp brdpVarB = brdrVarD.b();
        fcyh fcyhVarA = eicg.a(this.a);
        agmh agmhVar = new agmh(null, brdpVarB, this);
        agmiVar.e = null;
        agmiVar.d = 2;
        Object objA = fdin.a(fcyhVarA, agmhVar, agmiVar);
        return objA == fcylVar ? fcylVar : objA;
    }
}
