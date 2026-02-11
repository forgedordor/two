package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tgz {
    public final baif a;
    public final fdpl b;
    private final fcyh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tgz(fcyh fcyhVar, baif baifVar) {
        fcyhVar.getClass();
        this.c = fcyhVar;
        this.a = baifVar;
        bsbo bsboVarE = ParticipantsTable.e();
        bsboVarE.A("blockedParticipantsFlow");
        bsboVarE.h(new Function() { // from class: tgt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsbx bsbxVar = (bsbx) obj;
                bsbxVar.c();
                return bsbxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        this.b = new tgw(bmgj.a(bsboVarE.b()), this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, fcxy fcxyVar) throws Throwable {
        tgx tgxVar;
        if (fcxyVar instanceof tgx) {
            tgxVar = (tgx) fcxyVar;
            int i = tgxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tgxVar.c = i - Integer.MIN_VALUE;
            } else {
                tgxVar = new tgx(this, fcxyVar);
            }
        }
        Object objA = tgxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tgxVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.c);
            tgy tgyVar = new tgy(null, obj, this);
            tgxVar.c = 1;
            objA = fdin.a(fcyhVarA, tgyVar, tgxVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }
}
