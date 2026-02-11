package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ajzt implements anpj {
    public final akcd a;
    public final aroh b;
    private final fdjx c;
    private final int d;
    private final bbmn e;

    /* JADX DEBUG: Class process forced to load method for inline: akcd.d(botl):botb */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajzt(fdjx fdjxVar, bbmo bbmoVar, akcd akcdVar, aroh arohVar, int i) {
        botb botbVarD;
        this.c = fdjxVar;
        this.a = akcdVar;
        this.b = arohVar;
        this.d = i;
        if (arohVar.a()) {
            String[] strArr = botm.a;
            botl botlVar = new botl();
            botlVar.t(f().b());
            botbVarD = akcd.c(botlVar, true);
        } else {
            botbVarD = akcd.d(e());
        }
        this.e = bbmoVar.a(botbVarD.b(), "getTopConversations");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final botb g(botb botbVar) {
        bron bronVarA = bros.a();
        Function function = new Function() { // from class: ajzq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function2) {
                return Function$CC.$default$andThen(this, function2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new broc[]{((brob) obj).a};
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function2) {
                return Function$CC.$default$compose(this, function2);
            }
        };
        brob brobVar = bros.c;
        bronVarA.c((broc[]) function.apply(brobVar));
        String[] strArr = botm.a;
        botl botlVar = new botl();
        broc brocVar = brobVar.a;
        botlVar.ar(new dqxl("$V{J:parent_disallowed_join_tag} ISNULL", new Object[]{brocVar}));
        botbVar.h(botlVar);
        dqtr dqtrVarI = dqts.i(bronVarA.b(), brocVar, botm.c.a);
        ((dqos) dqtrVarI).e = "parent_disallowed_join_tag";
        botbVar.G(dqtrVarI);
        return botbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(final anpi anpiVar) {
        anpiVar.getClass();
        return this.e.f(new cqtk() { // from class: ajzn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                return anpiVar.a();
            }
        }, "TopConversationsSupplier::register", "TopConversationsSupplier::callback", "TopConversationsSupplier::unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.anpj
    public final eiju b() throws IOException {
        eieu eieuVarH = eiiy.h("TopConversationsSupplier#getTopConversations");
        try {
            eiju eijuVarC = auvw.c(this.c, fcyi.a, fdjz.a, new ajzs(this, null));
            eieuVarH.b(eijuVarC);
            fczl.a(eieuVarH, null);
            return eijuVarC;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final /* bridge */ /* synthetic */ Object c() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(botb botbVar, fcxy fcxyVar) throws Throwable {
        ajzr ajzrVar;
        if (fcxyVar instanceof ajzr) {
            ajzrVar = (ajzr) fcxyVar;
            int i = ajzrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajzrVar.c = i - Integer.MIN_VALUE;
            } else {
                ajzrVar = new ajzr(this, fcxyVar);
            }
        }
        Object objC = ajzrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ajzrVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarX = botbVar.b().x();
            eijuVarX.getClass();
            ajzrVar.c = 1;
            objC = fdxs.c(eijuVarX, ajzrVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(new BugleConversationId(((bojh) it.next()).C()));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final botl e() {
        botb botbVarE = botm.e();
        botbVarE.A("topConversationsInner");
        botbVarE.g(new Function() { // from class: ajzk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bopp) obj).a;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        botbVarE.B(0);
        botbVarE.y(this.d);
        botbVarE.i(new Function() { // from class: ajzl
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
                botlVar.c(bvdk.UNARCHIVED);
                return botlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bopp boppVar = botm.c;
        botbVarE.e(new bosy(boppVar.r, false), new bosy(boppVar.a, false));
        botb botbVarG = g(botbVarE);
        botl botlVar = new botl();
        botlVar.t(botbVarG.b());
        return botlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final botb f() {
        botb botbVarE = botm.e();
        botbVarE.A("topConversationsInner");
        botbVarE.g(new Function() { // from class: ajzo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bopp) obj).a;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        botbVarE.B(0);
        botbVarE.y(this.d);
        botbVarE.i(new Function() { // from class: ajzp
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
                botlVar.c(bvdk.UNARCHIVED);
                return botlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        String[] strArr = bodn.a;
        bodk bodkVar = new bodk(bodn.a);
        Function function = new Function() { // from class: ajzm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function2) {
                return Function$CC.$default$andThen(this, function2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new bocy[]{((bocx) obj).c};
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function2) {
                return Function$CC.$default$compose(this, function2);
            }
        };
        bocx bocxVar = bodn.c;
        bodkVar.c((bocy[]) function.apply(bocxVar));
        bodj bodjVarB = bodkVar.b();
        bocy bocyVar = bocxVar.b;
        bopp boppVar = botm.c;
        bopq bopqVar = boppVar.a;
        dqtr dqtrVarI = dqts.i(bodjVarB, bocyVar, bopqVar);
        ((dqos) dqtrVarI).e = "conversation_pin_join_tag";
        botbVarE.G(dqtrVarI);
        botbVarE.C(new dqxl("$V{J:conversation_pin_join_tag} DESC, $V DESC, $V DESC", new Object[]{bocxVar.c, boppVar.r, bopqVar}));
        return g(botbVarE);
    }
}
