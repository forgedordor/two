package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chqw implements chqo {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/profile/refresh/ProfilesRefresherImpl");
    public final anty b;
    public final aofc c;
    public final fcsu d;
    public final efwo e;
    private final fcsu f;
    private final fcyh g;
    private final fcyh h;
    private final fcsu i;
    private final cdku j;
    private final fcsu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chqw(fcsu fcsuVar, fcyh fcyhVar, fcyh fcyhVar2, fcsu fcsuVar2, anty antyVar, aofc aofcVar, fcsu fcsuVar3, cdku cdkuVar, fcsu fcsuVar4, efwo efwoVar) {
        fcsuVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        fcsuVar2.getClass();
        antyVar.getClass();
        aofcVar.getClass();
        fcsuVar3.getClass();
        cdkuVar.getClass();
        fcsuVar4.getClass();
        efwoVar.getClass();
        this.f = fcsuVar;
        this.g = fcyhVar;
        this.h = fcyhVar2;
        this.i = fcsuVar2;
        this.b = antyVar;
        this.c = aofcVar;
        this.d = fcsuVar3;
        this.j = cdkuVar;
        this.k = fcsuVar4;
        this.e = efwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0092, code lost:
    
        if (defpackage.fdin.a(r7, r2, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chqo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        chqq chqqVar;
        if (fcxyVar instanceof chqq) {
            chqqVar = (chqq) fcxyVar;
            int i = chqqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chqqVar.c = i - Integer.MIN_VALUE;
            } else {
                chqqVar = new chqq(this, fcxyVar);
            }
        }
        Object objC = chqqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chqqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.j.a();
            chqqVar.d = conversationIdType;
            chqqVar.c = 1;
            objC = fdxs.c(eijuVarA, chqqVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        conversationIdType = chqqVar.d;
        fctl.b(objC);
        if (!((Boolean) objC).booleanValue()) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/profile/refresh/ProfilesRefresherImpl", "conversationRefresh", 59, "ProfilesRefresherImpl.kt")).q("Unable to refresh conversation profiles, not signed into gaia");
            return fctx.a;
        }
        fcyh fcyhVarA = eicg.a(this.g);
        chqp chqpVar = new chqp(null, conversationIdType, this);
        chqqVar.d = null;
        chqqVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (d(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chqo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        chqr chqrVar;
        if (fcxyVar instanceof chqr) {
            chqrVar = (chqr) fcxyVar;
            int i = chqrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chqrVar.c = i - Integer.MIN_VALUE;
            } else {
                chqrVar = new chqr(this, fcxyVar);
            }
        }
        Object obj = chqrVar.a;
        Object obj2 = fcyl.a;
        int i2 = chqrVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            chqrVar.c = 1;
            Object objA = fdin.a(eicg.a(this.h), new chqt(null, this), chqrVar);
            if (objA != obj2) {
                objA = fctx.a;
            }
            if (objA != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        fctl.b(obj);
        chqrVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        chqs chqsVar;
        if (fcxyVar instanceof chqs) {
            chqsVar = (chqs) fcxyVar;
            int i = chqsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chqsVar.c = i - Integer.MIN_VALUE;
            } else {
                chqsVar = new chqs(this, fcxyVar);
            }
        }
        Object objC = chqsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chqsVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.j.a();
            chqsVar.c = 1;
            objC = fdxs.c(eijuVarA, chqsVar);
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
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f7, code lost:
    
        if (r13 != r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0187, code lost:
    
        if (defpackage.fdxs.c(r13, r0) == r1) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v0, types: [chqw] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0134 -> B:42:0x0135). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        chqu chquVar;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof chqu) {
            chquVar = (chqu) fcxyVar;
            int i = chquVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                chquVar.f = i - Integer.MIN_VALUE;
            } else {
                chquVar = new chqu(this, fcxyVar);
            }
        }
        Object objC = chquVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = chquVar.f;
        if (i2 == 0) {
            fctl.b(objC);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/profile/refresh/ProfilesRefresherImpl", "syncSelfProfileTokens", 99, "ProfilesRefresherImpl.kt")).q("Starting self profile token sync");
            eiju eijuVarA = this.j.a();
            chquVar.f = 1;
            objC = fdxs.c(eijuVarA, chquVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    fctl.b(objC);
                    ekgb ekgbVar = (ekgb) objC;
                    ekgbVar.getClass();
                    ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVar, 10));
                    it = ekgbVar.iterator();
                    arrayList = arrayList2;
                    if (it.hasNext()) {
                    }
                    return fcylVar;
                }
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objC);
                    return fctx.a;
                }
                ?? r2 = chquVar.c;
                ?? r5 = chquVar.b;
                ?? r6 = chquVar.a;
                fctl.b(objC);
                ArrayList arrayList3 = r2;
                Iterator it2 = r5;
                arrayList3.add((antv) objC);
                arrayList = r6;
                it = it2;
                if (it.hasNext()) {
                    aoer aoerVar = (aoer) it.next();
                    ajmu ajmuVar = (ajmu) this.i.b();
                    aoerVar.getClass();
                    chquVar.a = arrayList;
                    chquVar.b = it;
                    chquVar.c = arrayList;
                    chquVar.f = 4;
                    objC = ajmuVar.c(aoerVar, false, chquVar);
                    if (objC != fcylVar) {
                        r6 = arrayList;
                        arrayList3 = arrayList;
                        it2 = it;
                        arrayList3.add((antv) objC);
                        arrayList = r6;
                        it = it2;
                        if (it.hasNext()) {
                            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                Iterator it3 = arrayList.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    if (((antv) it3.next()) != null) {
                                        ekrw ekrwVarH2 = a.h();
                                        ekrwVarH2.X(eksq.a, "BugleProfiles");
                                        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/profile/refresh/ProfilesRefresherImpl", "syncSelfProfileTokens", 118, "ProfilesRefresherImpl.kt")).q("Got updated tokens, updating DB state");
                                        eiju eijuVarK = this.b.K(6);
                                        eijuVarK.getClass();
                                        chquVar.a = null;
                                        chquVar.b = null;
                                        chquVar.c = null;
                                        chquVar.f = 5;
                                    }
                                }
                            }
                            return fctx.a;
                        }
                    }
                }
                return fcylVar;
            }
            fctl.b(objC);
            if (((Boolean) objC).booleanValue()) {
                ekrw ekrwVarH3 = a.h();
                ekrwVarH3.X(eksq.a, "BugleProfiles");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/profile/refresh/ProfilesRefresherImpl", "syncSelfProfileTokens", 106, "ProfilesRefresherImpl.kt")).q("User did not accept onboarding screen, not syncing self profile token");
                return fctx.a;
            }
            eiju eijuVarB = this.c.a().b();
            eijuVarB.getClass();
            chquVar.f = 3;
            objC = fdxs.c(eijuVarB, chquVar);
        }
        if (!((Boolean) objC).booleanValue()) {
            ekrw ekrwVarH4 = a.h();
            ekrwVarH4.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/profile/refresh/ProfilesRefresherImpl", "syncSelfProfileTokens", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "ProfilesRefresherImpl.kt")).q("User not signed into gaia, not syncing self profile token");
            return fctx.a;
        }
        Object objB = this.k.b();
        objB.getClass();
        ctcm ctcmVar = (ctcm) fdct.b((Optional) objB);
        chquVar.f = 2;
        objC = e(ctcmVar, chquVar);
        if (objC != fcylVar) {
            if (((Boolean) objC).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        if (r8 != r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ctcm ctcmVar, fcxy fcxyVar) throws Throwable {
        chqv chqvVar;
        ctcm ctcmVar2;
        if (fcxyVar instanceof chqv) {
            chqvVar = (chqv) fcxyVar;
            int i = chqvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chqvVar.d = i - Integer.MIN_VALUE;
            } else {
                chqvVar = new chqv(this, fcxyVar);
            }
        }
        Object objA = chqvVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = chqvVar.d;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objA);
            if (ctcmVar != null) {
                chqvVar.a = ctcmVar;
                chqvVar.d = 1;
                objA = ctcmVar.a(chqvVar);
                ctcmVar2 = ctcmVar;
                if (objA != fcylVar) {
                }
                return fcylVar;
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            if (objA == ctch.ACTION_ACCEPT_NOTICE) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        Object obj = chqvVar.a;
        fctl.b(objA);
        ctcmVar2 = obj;
        if (fdbq.f(objA, this.e)) {
            chqvVar.a = null;
            chqvVar.d = 2;
            objA = ctcmVar2.b(chqvVar);
        }
        return Boolean.valueOf(z);
    }
}
