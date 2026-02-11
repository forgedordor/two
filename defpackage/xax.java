package defpackage;

import com.google.android.apps.messaging.R;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xax implements vwj {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendButtonClickHandler");
    public final fcyh b;
    public final xbj c;
    public final wyz d;
    public final xbk e;
    public final vwl f;
    public final wpa g;
    public final zue h;
    private final fdjx i;
    private final fdjx j;
    private final xbh k;
    private final wmp l;
    private final xag m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xax(fdjx fdjxVar, fcyh fcyhVar, fdjx fdjxVar2, xbj xbjVar, xbh xbhVar, zue zueVar, cqdr cqdrVar, wpa wpaVar, wmp wmpVar, wyz wyzVar, xag xagVar, xbk xbkVar, vwl vwlVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fdjxVar2.getClass();
        zueVar.getClass();
        cqdrVar.getClass();
        vwlVar.getClass();
        this.i = fdjxVar;
        this.b = fcyhVar;
        this.j = fdjxVar2;
        this.c = xbjVar;
        this.k = xbhVar;
        this.h = zueVar;
        this.g = wpaVar;
        this.l = wmpVar;
        this.d = wyzVar;
        this.m = xagVar;
        this.e = xbkVar;
        this.f = vwlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vwj
    public final Object a(vvs vvsVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new xal(null, vvsVar, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vwj
    public final Object b(vvw vvwVar, vto vtoVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new xao(null, vvwVar, vtoVar, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vwj
    public final Object c(vvw vvwVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new xam(null, vvwVar, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(vvw vvwVar, vwv vwvVar, vto vtoVar, fhaz fhazVar, vwk vwkVar, fcxy fcxyVar) {
        xan xanVar;
        if (fcxyVar instanceof xan) {
            xanVar = (xan) fcxyVar;
            int i = xanVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xanVar.c = i - Integer.MIN_VALUE;
            } else {
                xanVar = new xan(this, fcxyVar);
            }
        }
        xan xanVar2 = xanVar;
        Object objG = xanVar2.a;
        Object obj = fcyl.a;
        int i2 = xanVar2.c;
        if (i2 == 0) {
            fctl.b(objG);
            xanVar2.c = 1;
            objG = g(vvwVar, vwvVar, vtoVar, fhazVar, vwkVar, xanVar2);
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
        }
        Boolean bool = (Boolean) objG;
        bool.booleanValue();
        ekrw ekrwVarG = a.g();
        ekrwVarG.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendButtonClickHandler", "onSendClickWithTrace", 232, "DraftSendButtonClickHandler.kt")).q("Finished DraftSendButtonClickHandler queuing");
        return bool;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v4, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(vvw vvwVar, vwv vwvVar, vto vtoVar, fhaz fhazVar, vwk vwkVar, fcxy fcxyVar) throws Throwable {
        xap xapVar;
        xax xaxVar;
        if (fcxyVar instanceof xap) {
            xapVar = (xap) fcxyVar;
            int i = xapVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xapVar.c = i - Integer.MIN_VALUE;
            } else {
                xapVar = new xap(this, fcxyVar);
            }
        }
        xap xapVar2 = xapVar;
        Object objF = xapVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xapVar2.c;
        if (i2 == 0) {
            fctl.b(objF);
            xapVar2.c = 1;
            xaxVar = this;
            objF = xaxVar.f(vvwVar, vwvVar, vtoVar, fhazVar, vwkVar, xapVar2);
            if (objF == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
            xaxVar = this;
        }
        fcti fctiVar = (fcti) objF;
        wyj wyjVar = (wyj) fctiVar.a;
        fhaz fhazVar2 = (fhaz) fctiVar.b;
        zue zueVar = xaxVar.h;
        fhazVar2.getClass();
        cmxk cmxkVar = (cmxk) ((ConcurrentHashMap) zueVar.a.x.get(cmxm.SEND_BUTTON_ACCURATE.ordinal())).get(fhazVar2.b);
        if (cmxkVar != null) {
            cmxkVar.a(ajfo.b);
        }
        return wyjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(vvw vvwVar, vwv vwvVar, vto vtoVar, fhaz fhazVar, vwk vwkVar, fcxy fcxyVar) throws Throwable {
        xaq xaqVar;
        vvw vvwVar2;
        vwv vwvVar2;
        fhaz fhazVar2;
        vto vtoVar2;
        vwk vwkVar2;
        fhaz fhazVar3;
        wzb wzbVar;
        if (fcxyVar instanceof xaq) {
            xaqVar = (xaq) fcxyVar;
            int i = xaqVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                xaqVar.e = i - Integer.MIN_VALUE;
            } else {
                xaqVar = new xaq(this, fcxyVar);
            }
        }
        Object objC = xaqVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = xaqVar.e;
        wyj wyjVar = null;
        if (i2 == 0) {
            fctl.b(objC);
            xbh xbhVar = this.k;
            xaqVar.a = vvwVar;
            xaqVar.b = vwvVar;
            xaqVar.f = vtoVar;
            xaqVar.g = fhazVar;
            xaqVar.h = vwkVar;
            xaqVar.e = 1;
            objC = xbhVar.c(vvwVar, vwvVar, fhazVar, xaqVar);
            if (objC != fcylVar) {
                vvwVar2 = vvwVar;
                vwvVar2 = vwvVar;
                fhazVar2 = fhazVar;
                vtoVar2 = vtoVar;
                vwkVar2 = vwkVar;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fhazVar3 = (fhaz) xaqVar.a;
            fctl.b(objC);
            wzbVar = (wzb) objC;
            if (!(wzbVar instanceof wyj)) {
                wyjVar = (wyj) wzbVar;
            } else {
                if (!(wzbVar instanceof wza)) {
                    throw new fctg();
                }
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendButtonClickHandler", "prepareToSendReturnTrace", 318, "DraftSendButtonClickHandler.kt")).t("Sending preparation failure: %s", wzbVar);
                wmp wmpVar = this.l;
                wza wzaVar = (wza) wzbVar;
                wzaVar.getClass();
                wmq wmqVar = wmq.a;
                int i3 = wzaVar.a - 1;
                if (i3 == 0) {
                    wmpVar.j();
                } else if (i3 == 1) {
                    wmp.m(wmpVar, wmp.n(wmpVar, R.string.network_not_ready_notice_text), null, null, null, 14);
                } else if (i3 == 2 || i3 == 3) {
                    wmpVar.k();
                } else if (i3 == 4) {
                    wmpVar.f();
                } else if (i3 != 5) {
                    wmp.m(wmpVar, wmp.n(wmpVar, R.string.download_failed_notice_text), null, null, null, 14);
                }
            }
            return new fcti(wyjVar, fhazVar3);
        }
        vwk vwkVar3 = xaqVar.h;
        fhazVar2 = xaqVar.g;
        vto vtoVar3 = xaqVar.f;
        Object obj = xaqVar.b;
        vvw vvwVar3 = (vvw) xaqVar.a;
        fctl.b(objC);
        vwkVar2 = vwkVar3;
        vtoVar2 = vtoVar3;
        vwvVar2 = obj;
        vvwVar2 = vvwVar3;
        fhaz fhazVar4 = (fhaz) objC;
        if (fhazVar4 == null) {
            return new fcti(null, fhazVar2);
        }
        wyz wyzVar = this.d;
        xaqVar.a = fhazVar4;
        xaqVar.b = null;
        xaqVar.f = null;
        xaqVar.g = null;
        xaqVar.h = null;
        xaqVar.e = 2;
        wyy wyyVar = (wyy) wyzVar;
        objC = fdin.a(eicg.a(wyyVar.b), new wyt(null, vvwVar2, vwvVar2, wyyVar, vwkVar2, fhazVar4, vtoVar2), xaqVar);
        if (objC != fcylVar) {
            fhazVar3 = fhazVar4;
            wzbVar = (wzb) objC;
            if (!(wzbVar instanceof wyj)) {
            }
            return new fcti(wyjVar, fhazVar3);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(vvw vvwVar, vwv vwvVar, vto vtoVar, fhaz fhazVar, vwk vwkVar, fcxy fcxyVar) throws Throwable {
        xau xauVar;
        xau xauVar2;
        vvw vvwVar2;
        vwv vwvVar2;
        vwk vwkVar2;
        vvw vvwVar3;
        Boolean bool;
        if (fcxyVar instanceof xau) {
            xauVar = (xau) fcxyVar;
            int i = xauVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                xauVar.d = i - Integer.MIN_VALUE;
            } else {
                xauVar = new xau(this, fcxyVar);
            }
        }
        xau xauVar3 = xauVar;
        Object objC = xauVar3.b;
        Object obj = fcyl.a;
        int i2 = xauVar3.d;
        if (i2 == 0) {
            fctl.b(objC);
            ekrw ekrwVarG = a.g();
            ekrwVarG.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/DraftSendButtonClickHandler", "queueForSending", 250, "DraftSendButtonClickHandler.kt")).q("Starting DraftSendButtonClickHandler.queueForSending");
            xauVar3.e = vvwVar;
            xauVar3.a = vwvVar;
            xauVar3.f = vwkVar;
            xauVar3.d = 1;
            Object objE = e(vvwVar, vwvVar, vtoVar, fhazVar, vwkVar, xauVar3);
            xauVar2 = xauVar3;
            if (objE != obj) {
                vvwVar2 = vvwVar;
                vwvVar2 = vwvVar;
                vwkVar2 = vwkVar;
                objC = objE;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vvwVar3 = xauVar3.e;
            fctl.b(objC);
            bool = (Boolean) objC;
            if (bool.booleanValue()) {
                xag xagVar = this.m;
                vvwVar3.getClass();
                Set<zoo> set = (Set) xagVar.c.b();
                ekrw ekrwVarG2 = xag.a.g();
                ekrwVarG2.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarG2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/SendListener", "onSendQueued", 31, "SendListener.kt")).t("Invoking sendQueuedListeners %s", set);
                for (zoo zooVar : set) {
                    if (vvwVar3.g != null) {
                        zooVar.a.a.f(true);
                    }
                }
            }
            return bool;
        }
        vwk vwkVar3 = xauVar3.f;
        Object obj2 = xauVar3.a;
        vvwVar2 = xauVar3.e;
        fctl.b(objC);
        vwvVar2 = obj2;
        xauVar2 = xauVar3;
        vwkVar2 = vwkVar3;
        wyj wyjVar = (wyj) objC;
        if (wyjVar == null) {
            return false;
        }
        fdjx fdjxVar = this.i;
        fcyi fcyiVar = fcyi.a;
        fdkf fdkfVarB = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new xat(null, this, wyjVar, vvwVar2, vwvVar2, vwkVar2));
        xauVar2.e = vvwVar2;
        xauVar2.a = null;
        xauVar2.f = null;
        xauVar2.d = 2;
        objC = fdkfVarB.c(xauVar2);
        if (objC != obj) {
            vvwVar3 = vvwVar2;
            bool = (Boolean) objC;
            if (bool.booleanValue()) {
            }
            return bool;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(vvw vvwVar, fcxy fcxyVar) {
        xaw xawVar;
        fhaz fhazVarA;
        if (fcxyVar instanceof xaw) {
            xawVar = (xaw) fcxyVar;
            int i = xawVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xawVar.c = i - Integer.MIN_VALUE;
            } else {
                xawVar = new xaw(this, fcxyVar);
            }
        }
        Object obj = xawVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xawVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdjx fdjxVar = this.j;
            fhazVarA = cqdr.a();
            fcyh fcyhVarA = eicg.a(fdjxVar.hE());
            xav xavVar = new xav(null, this, fhazVarA);
            xawVar.d = vvwVar;
            xawVar.e = fhazVarA;
            xawVar.c = 1;
            if (fdin.a(fcyhVarA, xavVar, xawVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fhaz fhazVar = xawVar.e;
            vvw vvwVar2 = xawVar.d;
            fctl.b(obj);
            fhazVarA = fhazVar;
            vvwVar = vvwVar2;
        }
        xag xagVar = this.m;
        vvwVar.getClass();
        Set set = (Set) xagVar.b.b();
        ekrw ekrwVarG = xag.a.g();
        ekrwVarG.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/SendListener", "onSendClicked", 22, "SendListener.kt")).t("Invoking sendClickedListeners %s", set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((vwm) it.next()).a(vvwVar);
        }
        fhazVarA.getClass();
        return fhazVarA;
    }
}
