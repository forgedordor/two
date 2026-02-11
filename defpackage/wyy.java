package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wyy implements wyz {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/MapiMessageSender");
    public final fcyh b;
    public final ajlu c;
    public final ajlw d;
    public final ConversationId e;
    public final wms f;
    public final doht g;
    public final vvh h;
    public final fcsu i;
    public final amif j;
    private final fdpl k;
    private final anxf l;
    private final fcsu m;
    private final fdpl n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wyy(fcyh fcyhVar, ajlu ajluVar, ajlw ajlwVar, fdpl fdplVar, ConversationId conversationId, anxf anxfVar, wms wmsVar, doht dohtVar, amif amifVar, vvh vvhVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fcyhVar.getClass();
        ajluVar.getClass();
        ajlwVar.getClass();
        fdplVar.getClass();
        conversationId.getClass();
        amifVar.getClass();
        vvhVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.b = fcyhVar;
        this.c = ajluVar;
        this.d = ajlwVar;
        this.k = fdplVar;
        this.e = conversationId;
        this.l = anxfVar;
        this.f = wmsVar;
        this.g = dohtVar;
        this.j = amifVar;
        this.h = vvhVar;
        this.i = fcsuVar;
        this.m = fcsuVar2;
        this.n = ((ardn) fcsuVar2.b()).a() ? new wyx(fdplVar) : new auxq(new fdae() { // from class: wyh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fcvp.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        wym wymVar;
        if (fcxyVar instanceof wym) {
            wymVar = (wym) fcxyVar;
            int i = wymVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wymVar.c = i - Integer.MIN_VALUE;
            } else {
                wymVar = new wym(this, fcxyVar);
            }
        }
        Object objC = wymVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wymVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fdpl fdplVar = this.k;
            wymVar.c = 1;
            objC = fdtc.c(fdplVar, wymVar);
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
        fctl.b(objC);
        ekgb ekgbVar = (ekgb) objC;
        if (ekgbVar == null) {
            return false;
        }
        anxf anxfVar = this.l;
        fdap fdapVar = new fdap() { // from class: wyg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                anyy anyyVar = (anyy) obj;
                anyyVar.getClass();
                return Boolean.valueOf(anyyVar.g());
            }
        };
        wymVar.c = 2;
        Object objA = anxfVar.a(ekgbVar, fdapVar, wymVar);
        return objA == fcylVar ? fcylVar : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, String str, Long l, fcxy fcxyVar) throws Throwable {
        wyn wynVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof wyn) {
            wynVar = (wyn) fcxyVar;
            int i = wynVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wynVar.c = i - Integer.MIN_VALUE;
            } else {
                wynVar = new wyn(this, fcxyVar);
            }
        }
        Object obj = wynVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wynVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(wynVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("MapiMessageSender#convertAttachments");
            try {
                wyp wypVar = new wyp(str, list, this, l, null);
                wynVar.d = eieuVarH;
                wynVar.c = 1;
                Object objA = fdjy.a(wypVar, wynVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj = objA;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = wynVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        List list2 = (List) obj;
        fczl.a(eieuVar, null);
        return list2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(vvw vvwVar, fcxy fcxyVar) throws Throwable {
        wyq wyqVar;
        List list;
        if (fcxyVar instanceof wyq) {
            wyqVar = (wyq) fcxyVar;
            int i = wyqVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wyqVar.d = i - Integer.MIN_VALUE;
            } else {
                wyqVar = new wyq(this, fcxyVar);
            }
        }
        Object objC = wyqVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = wyqVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            cilq cilqVar = vvwVar.j;
            if (cilqVar == null) {
                int i3 = ekgb.d;
                ekgb ekgbVar = ekoe.a;
                ekgbVar.getClass();
                return ekgbVar;
            }
            fdpl fdplVar = this.n;
            List list2 = cilqVar.a;
            wyqVar.a = list2;
            wyqVar.d = 1;
            objC = fdtc.c(fdplVar, wyqVar);
            list = list2;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = wyqVar.a;
            fctl.b(objC);
            list = obj;
        }
        Map map = (Map) objC;
        if (map == null) {
            int i4 = ekgb.d;
            ekgb ekgbVar2 = ekoe.a;
            ekgbVar2.getClass();
            return ekgbVar2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (map.containsKey(((cilo) obj2).e)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new wyr((cilo) it.next(), map));
        }
        return ekfv.a(arrayList2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(vvw vvwVar, fcxy fcxyVar) throws Throwable {
        wys wysVar;
        String str;
        String str2;
        ekgb ekgbVar;
        String str3;
        if (fcxyVar instanceof wys) {
            wysVar = (wys) fcxyVar;
            int i = wysVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wysVar.c = i - Integer.MIN_VALUE;
            } else {
                wysVar = new wys(this, fcxyVar);
            }
        }
        Object obj = wysVar.a;
        Object obj2 = fcyl.a;
        int i2 = wysVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            str = vvwVar.a;
            if (str == null || str.length() <= 0) {
                str = null;
            }
            str2 = vvwVar.c;
            if (str2 == null || str2.length() <= 0) {
                str2 = null;
            }
            if (!((ardn) this.m.b()).a()) {
                int i3 = ekgb.d;
                ekgbVar = ekoe.a;
                if (str2 == null || vvwVar.d) {
                    boolean z = vvwVar.d;
                    ekgbVar.getClass();
                    return new wyl(str, str2, z, ekgbVar);
                }
                if (str == null) {
                    return null;
                }
                ekgbVar.getClass();
                return new wyk(str, ekgbVar);
            }
            wysVar.d = vvwVar;
            wysVar.e = str;
            wysVar.f = str2;
            wysVar.c = 1;
            Object objC = c(vvwVar, wysVar);
            if (objC == obj2) {
                return obj2;
            }
            str3 = str;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = wysVar.f;
            str3 = wysVar.e;
            vvw vvwVar2 = wysVar.d;
            fctl.b(obj);
            str2 = str4;
            vvwVar = vvwVar2;
        }
        ekgbVar = (ekgb) obj;
        str = str3;
        if (str2 == null) {
        }
        boolean z2 = vvwVar.d;
        ekgbVar.getClass();
        return new wyl(str, str2, z2, ekgbVar);
    }
}
