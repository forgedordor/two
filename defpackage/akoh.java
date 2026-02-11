package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akoh extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ eiju c;
    final /* synthetic */ boolean d;
    final /* synthetic */ akol e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akoh(eiju eijuVar, boolean z, akol akolVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = eijuVar;
        this.d = z;
        this.e = akolVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akoh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Optional map;
        Optional optional;
        ekgb ekgbVarR;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVar = this.c;
            this.b = 1;
            obj = fdxs.c(eijuVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            Object obj2 = this.a;
            fctl.b(obj);
            optional = obj2;
            if (((Boolean) obj).booleanValue()) {
                map = optional;
                ekgbVarR = ekgb.r(map.get());
                ekgbVarR.getClass();
                return ekgbVarR;
            }
            int i2 = ekgb.d;
            ekgbVarR = ekoe.a;
            ekgbVarR.getClass();
            return ekgbVarR;
        }
        fctl.b(obj);
        final fdap fdapVar = new fdap() { // from class: akof
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj3) {
                return new BugleConversationId(((bojh) obj3).C());
            }
        };
        map = ((Optional) obj).map(new Function() { // from class: akog
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj3) {
                return fdapVar.invoke(obj3);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        if (!map.isEmpty()) {
            if (map.isPresent() && this.d) {
                akbs akbsVar = (akbs) this.e.c.b();
                ConversationIdType conversationIdType = ((BugleConversationId) map.get()).a;
                this.a = map;
                this.b = 2;
                Object objC = akbsVar.c(conversationIdType, this);
                if (objC != fcylVar) {
                    optional = map;
                    obj = objC;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return fcylVar;
            }
            ekgbVarR = ekgb.r(map.get());
            ekgbVarR.getClass();
            return ekgbVarR;
        }
        int i22 = ekgb.d;
        ekgbVarR = ekoe.a;
        ekgbVarR.getClass();
        return ekgbVarR;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akoh(this.c, this.d, this.e, fcxyVar);
    }
}
