package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cthm extends cayv {
    public static final /* synthetic */ int a = 0;
    private final fdjx b;
    private final cthb c;
    private final cths d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        cdag.e(cdag.b, "starred_message_configuration_batch_size", 100);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cthm(fdjx fdjxVar, cthb cthbVar, cths cthsVar) {
        fdjxVar.getClass();
        this.b = fdjxVar;
        this.c = cthbVar;
        this.d = cthsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("StarAnalyticsWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = cthd.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        cthd cthdVar = (cthd) evuhVar;
        cthdVar.getClass();
        return auvw.c(this.b, fcyi.a, fdjz.a, new cthk(this, cthdVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(bqrm bqrmVar, fcxy fcxyVar) throws Throwable {
        cthj cthjVar;
        Object objB;
        if (fcxyVar instanceof cthj) {
            cthjVar = (cthj) fcxyVar;
            int i = cthjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cthjVar.c = i - Integer.MIN_VALUE;
            } else {
                cthjVar = new cthj(this, fcxyVar);
            }
        }
        Object obj = cthjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cthjVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            String[] strArr = PartsTable.a;
            PartsTable.BindData bindData = (PartsTable.BindData) bqrmVar.aw("parts", PartsTable.BindData.class);
            cthb cthbVar = this.c;
            bindData.getClass();
            cthjVar.c = 1;
            if (TextUtils.isEmpty(bindData.L())) {
                objB = cthb.a.contains(bindData.I()) ? fcva.b(ctht.g) : cthb.b.contains(bindData.I()) ? fcva.b(ctht.h) : fcva.b(ctht.i);
            } else {
                String strL = bindData.L();
                strL.getClass();
                objB = cthbVar.a(strL, cthjVar);
            }
            obj = objB;
            if (obj == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        for (ctht cthtVar : (Iterable) obj) {
            cths cthsVar = this.d;
            cthtVar.getClass();
            ((ains) cthsVar.a.b()).e("Bugle.Star.Message.Type.Counts", cthtVar.j);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v12, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00e9 -> B:19:0x00eb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(cthd cthdVar, fcxy fcxyVar) {
        cthl cthlVar;
        ekqh ekqhVar;
        if (fcxyVar instanceof cthl) {
            cthlVar = (cthl) fcxyVar;
            int i = cthlVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cthlVar.d = i - Integer.MIN_VALUE;
            } else {
                cthlVar = new cthl(this, fcxyVar);
            }
        }
        Object obj = cthlVar.b;
        Object obj2 = fcyl.a;
        int i2 = cthlVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            final long j = cthdVar.b;
            String[] strArr = bqsm.a;
            bqsh bqshVar = new bqsh(bqsm.a);
            bqshVar.A("getStarredMessages");
            bqshVar.e(new Function() { // from class: cthe
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    bqsl bqslVar = (bqsl) obj3;
                    int i3 = cthm.a;
                    bqslVar.b(new MessageIdType(j));
                    return bqslVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bqshVar.d(new Function() { // from class: cthf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    bqrv bqrvVar = (bqrv) obj3;
                    int i3 = cthm.a;
                    bqrvVar.getClass();
                    return new bqrw[]{bqrvVar.a, bqrvVar.b};
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.e(new Function() { // from class: cthg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    bran branVar = (bran) obj3;
                    int i3 = cthm.a;
                    branVar.getClass();
                    return new brao[]{branVar.a, branVar.c, branVar.y};
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bsbo bsboVarE = ParticipantsTable.e();
            bsboVarE.e(new Function() { // from class: cthh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    brzh brzhVar = (brzh) obj3;
                    int i3 = cthm.a;
                    brzhVar.getClass();
                    return new brzi[]{brzhVar.a, brzhVar.r, brzhVar.f, brzhVar.d};
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bsbm bsbmVarB = bsboVarE.b();
            brzi brziVar = ParticipantsTable.c.a;
            bran branVar = MessagesTable.c;
            brdrVarD.E(dqts.i(bsbmVarB, brziVar, branVar.c).g());
            bsje bsjeVarC = PartsTable.c();
            bsjeVarC.e(new Function() { // from class: cthi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    bsgr bsgrVar = (bsgr) obj3;
                    int i3 = cthm.a;
                    bsgrVar.getClass();
                    return new bsgs[]{bsgrVar.a, bsgrVar.c, bsgrVar.f, bsgrVar.b};
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bsjc bsjcVarB = bsjeVarC.b();
            bsgs bsgsVar = PartsTable.d.b;
            brao braoVar = branVar.a;
            brdrVarD.E(dqts.i(bsjcVarB, bsgsVar, braoVar).g());
            bqshVar.E(dqts.i(brdrVarD.b(), braoVar, bqsm.c.b).g());
            ekgb ekgbVarZ = bqshVar.b().z();
            ekgbVarZ.getClass();
            ekqh it = ekgbVarZ.iterator();
            it.getClass();
            ekqhVar = it;
            if (ekqhVar.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = cthlVar.a;
            ekqhVar = cthlVar.e;
            fctl.b(obj);
            Object obj4 = obj3;
            obj4.getClass();
            String[] strArr2 = MessagesTable.a;
            bqrm bqrmVar = (dqpd) obj4;
            MessagesTable.BindData bindData = (MessagesTable.BindData) bqrmVar.aw("messages", MessagesTable.BindData.class);
            String[] strArr3 = ParticipantsTable.a;
            ParticipantsTable.BindData bindData2 = (ParticipantsTable.BindData) bqrmVar.aw("participants", ParticipantsTable.BindData.class);
            bindData2.getClass();
            bindData.getClass();
            ((ains) this.d.a.b()).e("Bugle.Star.Sender.Type.Counts", TextUtils.isEmpty(bindData2.S()) ? fdbq.f(bindData.Z(), bindData.aa()) ? 1 : 3 : 2);
            if (ekqhVar.hasNext()) {
                bqrm bqrmVar2 = (bqrm) ekqhVar.next();
                bqrmVar2.getClass();
                cthlVar.e = (ekfx) ekqhVar;
                cthlVar.a = bqrmVar2;
                cthlVar.d = 1;
                Object objK = k(bqrmVar2, cthlVar);
                obj4 = bqrmVar2;
                if (objK == obj2) {
                    return obj2;
                }
                obj4.getClass();
                String[] strArr22 = MessagesTable.a;
                bqrm bqrmVar3 = (dqpd) obj4;
                MessagesTable.BindData bindData3 = (MessagesTable.BindData) bqrmVar3.aw("messages", MessagesTable.BindData.class);
                String[] strArr32 = ParticipantsTable.a;
                ParticipantsTable.BindData bindData22 = (ParticipantsTable.BindData) bqrmVar3.aw("participants", ParticipantsTable.BindData.class);
                bindData22.getClass();
                bindData3.getClass();
                ((ains) this.d.a.b()).e("Bugle.Star.Sender.Type.Counts", TextUtils.isEmpty(bindData22.S()) ? fdbq.f(bindData3.Z(), bindData3.aa()) ? 1 : 3 : 2);
                if (ekqhVar.hasNext()) {
                    return cbcw.i();
                }
            }
        }
    }
}
