package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.io.IOException;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvph implements cvpb {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/ui/conversation/banners2o/addcontact/dataservice2/AddContactBanner2DataServiceImpl");
    public final ConversationId b;
    public final fdpl c;
    public final fdpl d;
    public final fcsu e;
    private final ajmh f;
    private final cssx g;
    private final fcsu h;
    private final fcsu i;
    private final Integer j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvph(ConversationId conversationId, fdpl fdplVar, fdpl fdplVar2, ajmh ajmhVar, fcsu fcsuVar, cssx cssxVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        conversationId.getClass();
        fdplVar.getClass();
        fdplVar2.getClass();
        ajmhVar.getClass();
        fcsuVar.getClass();
        cssxVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = conversationId;
        this.c = fdplVar;
        this.d = fdplVar2;
        this.f = ajmhVar;
        this.e = fcsuVar;
        this.g = cssxVar;
        this.h = fcsuVar2;
        this.i = fcsuVar3;
        this.j = (Integer) cvow.a.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean e(ResolvedRecipient resolvedRecipient) {
        return (resolvedRecipient == null || resolvedRecipient.g().C()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final boolean f(ResolvedRecipient resolvedRecipient) throws IOException {
        eieu eieuVarA = eiiy.a("AddContactBanner2DataServiceImpl#isRecipientVerifiableBusiness");
        try {
            boolean z = false;
            if (this.g.b()) {
                if (resolvedRecipient.I().a()) {
                    z = true;
                }
            }
            fczl.a(eieuVarA, null);
            return z;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cvpc cvpcVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof cvpc) {
            cvpcVar = (cvpc) fcxyVar;
            int i = cvpcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvpcVar.c = i - Integer.MIN_VALUE;
            } else {
                cvpcVar = new cvpc(this, fcxyVar);
            }
        }
        Object obj = cvpcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cvpcVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarA = eiiy.a("AddContactBanner2DataServiceImpl#anyLatestMessageIsOtp");
            try {
                eiju eijuVarO = this.f.O(Math.max(this.j.intValue() * 10, 1));
                cvpcVar.d = eieuVarA;
                cvpcVar.c = 1;
                Object objC = fdxs.c(eijuVarO, cvpcVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                eieuVar = eieuVarA;
                obj = objC;
            } catch (Throwable th2) {
                eieuVar = eieuVarA;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cvpcVar.d;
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
        ekgb ekgbVar = (ekgb) obj;
        ekgbVar.getClass();
        if (ekgbVar.isEmpty()) {
            z = false;
        } else {
            Iterator<E> it = ekgbVar.iterator();
            while (it.hasNext()) {
                if (((ajlt) it.next()).D() == 2) {
                    break;
                }
            }
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        fczl.a(eieuVar, null);
        return boolValueOf;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0036 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:73:? */
    /* JADX DEBUG: Type inference failed for r12v6. Raw type applied. Possible types: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [cvph] */
    /* JADX WARN: Type inference failed for: r12v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ekgb ekgbVar, ajlk ajlkVar, fcxy fcxyVar) throws Throwable {
        cvpe cvpeVar;
        eieu eieuVarA;
        ?? r13;
        Object objA;
        ResolvedRecipient resolvedRecipient;
        ekrd ekrdVar;
        Object obj;
        Object objA2;
        Object obj2;
        if (fcxyVar instanceof cvpe) {
            cvpeVar = (cvpe) fcxyVar;
            int i = cvpeVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvpeVar.g = i - Integer.MIN_VALUE;
            } else {
                cvpeVar = new cvpe(this, fcxyVar);
            }
        }
        Object obj3 = cvpeVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = cvpeVar.g;
        if (i2 == 0) {
            fctl.b(obj3);
            eieuVarA = eiiy.a("AddContactBanner2DataServiceImpl#getValidRecipient");
            try {
                if (!ekgbVar.isEmpty() && ajlkVar.c() == ajlj.ONE_ON_ONE) {
                    ResolvedRecipient resolvedRecipient2 = (ResolvedRecipient) ekgbVar.get(0);
                    if (resolvedRecipient2.g().w()) {
                        throw new IllegalArgumentException("AddContactBanner2DataServiceImpl#getValidRecipient: a recipient's identity should never be empty in a 1:1 conversation!");
                    }
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleBanners");
                    ekrd ekrdVar2 = (ekrd) ekrwVarH;
                    ekrdVar2.X(cvoy.a, Boolean.valueOf(resolvedRecipient2.H().b()));
                    ekrdVar2.X(cvoy.b, Boolean.valueOf(resolvedRecipient2.z()));
                    ekrz ekrzVar = cvoy.c;
                    cvpeVar.a = eieuVarA;
                    cvpeVar.b = resolvedRecipient2;
                    cvpeVar.c = ekrzVar;
                    cvpeVar.d = ekrdVar2;
                    cvpeVar.g = 1;
                    objA = a(cvpeVar);
                    if (objA != fcylVar) {
                        resolvedRecipient = resolvedRecipient2;
                        ekrdVar = ekrdVar2;
                        obj = ekrzVar;
                        ekrdVar.X((ekrz) obj, objA);
                        ekrdVar.X(cvoy.d, Boolean.valueOf(true ^ e(resolvedRecipient)));
                        ekrz ekrzVar2 = cvoy.e;
                        resolvedRecipient.getClass();
                        ekrdVar.X(ekrzVar2, Boolean.valueOf(f(resolvedRecipient)));
                        ekrdVar.X(cvoy.h, Boolean.valueOf(resolvedRecipient.g().z()));
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/ui/conversation/banners2o/addcontact/dataservice2/AddContactBanner2DataServiceImpl", "getValidRecipient", 129, "AddContactBanner2DataServiceImpl.kt")).q("Check is participant valid for add contact banner");
                        if (!resolvedRecipient.A()) {
                            cvpeVar.a = eieuVarA;
                            cvpeVar.b = resolvedRecipient;
                            cvpeVar.c = null;
                            cvpeVar.d = null;
                            cvpeVar.g = 2;
                            objA2 = a(cvpeVar);
                            if (objA2 != fcylVar) {
                            }
                        }
                    }
                    return fcylVar;
                }
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleBanners");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/ui/conversation/banners2o/addcontact/dataservice2/AddContactBanner2DataServiceImpl", "getValidRecipient", 110, "AddContactBanner2DataServiceImpl.kt")).q("Invalid participant for add contact, group conversation or no recipients");
                fczl.a(eieuVarA, null);
                return null;
            } catch (Throwable th) {
                th = th;
                r13 = eieuVarA;
                throw th;
            }
        }
        if (i2 == 1) {
            ?? r12 = cvpeVar.d;
            obj = cvpeVar.c;
            ?? r2 = cvpeVar.b;
            ?? r9 = cvpeVar.a;
            try {
                fctl.b(obj3);
                objA = obj3;
                eieuVarA = r9;
                resolvedRecipient = r2;
                ekrdVar = r12;
                ekrdVar.X((ekrz) obj, objA);
                ekrdVar.X(cvoy.d, Boolean.valueOf(true ^ e(resolvedRecipient)));
                ekrz ekrzVar22 = cvoy.e;
                resolvedRecipient.getClass();
                ekrdVar.X(ekrzVar22, Boolean.valueOf(f(resolvedRecipient)));
                ekrdVar.X(cvoy.h, Boolean.valueOf(resolvedRecipient.g().z()));
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/ui/conversation/banners2o/addcontact/dataservice2/AddContactBanner2DataServiceImpl", "getValidRecipient", 129, "AddContactBanner2DataServiceImpl.kt")).q("Check is participant valid for add contact banner");
                if (!resolvedRecipient.A() && !resolvedRecipient.z() && !resolvedRecipient.H().b() && !resolvedRecipient.g().z() && !f(resolvedRecipient) && e(resolvedRecipient)) {
                    cvpeVar.a = eieuVarA;
                    cvpeVar.b = resolvedRecipient;
                    cvpeVar.c = null;
                    cvpeVar.d = null;
                    cvpeVar.g = 2;
                    objA2 = a(cvpeVar);
                    if (objA2 != fcylVar) {
                        r13 = eieuVarA;
                        obj3 = objA2;
                        obj2 = resolvedRecipient;
                        if (((Boolean) obj3).booleanValue()) {
                        }
                    }
                    return fcylVar;
                }
            } catch (Throwable th2) {
                th = th2;
                r13 = r9;
                throw th;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = cvpeVar.b;
            r13 = cvpeVar.a;
            try {
                fctl.b(obj3);
                r13 = r13;
                if (((Boolean) obj3).booleanValue()) {
                    fczl.a(r13, null);
                    return obj2;
                }
                eieuVarA = r13;
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(r13, th);
                    throw th4;
                }
            }
        }
        fczl.a(eieuVarA, null);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061 A[Catch: all -> 0x0029, TryCatch #1 {all -> 0x0029, blocks: (B:12:0x0025, B:22:0x0050, B:23:0x0059, B:25:0x0061, B:30:0x0076, B:33:0x007e), top: B:45:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cvpf cvpfVar;
        eieu eieuVar;
        Throwable th;
        ekqh it;
        if (fcxyVar instanceof cvpf) {
            cvpfVar = (cvpf) fcxyVar;
            int i = cvpfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvpfVar.c = i - Integer.MIN_VALUE;
            } else {
                cvpfVar = new cvpf(this, fcxyVar);
            }
        }
        Object obj = cvpfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cvpfVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarA = eiiy.a("AddContactBanner2DataServiceImpl#isEarliestNonSystemMessageIncoming");
            try {
                eiju eijuVarN = this.f.N(5);
                cvpfVar.d = eieuVarA;
                cvpfVar.c = 1;
                Object objC = fdxs.c(eijuVarN, cvpfVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                eieuVar = eieuVarA;
                obj = objC;
                it = ((ekgb) obj).iterator();
                it.getClass();
                while (it.hasNext()) {
                }
                fczl.a(eieuVar, null);
                return false;
            } catch (Throwable th2) {
                eieuVar = eieuVarA;
                th = th2;
                throw th;
            }
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        eieuVar = cvpfVar.d;
        try {
            fctl.b(obj);
            it = ((ekgb) obj).iterator();
            it.getClass();
            while (it.hasNext()) {
                int iD = ((ajlt) it.next()).d().d();
                if (iD != 3) {
                    if (iD != 1) {
                        z = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    fczl.a(eieuVar, null);
                    return boolValueOf;
                }
            }
            fczl.a(eieuVar, null);
            return false;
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        cvpg cvpgVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof cvpg) {
            cvpgVar = (cvpg) fcxyVar;
            int i = cvpgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvpgVar.c = i - Integer.MIN_VALUE;
            } else {
                cvpgVar = new cvpg(this, fcxyVar);
            }
        }
        Object obj = cvpgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cvpgVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarA = eiiy.a("AddContactBanner2DataServiceImpl#isNotDismissed");
            try {
                eiju eijuVarA = ((cvpi) this.e.b()).a(this.b);
                eijuVarA.getClass();
                cvpgVar.d = eieuVarA;
                cvpgVar.c = 1;
                Object objC = fdxs.c(eijuVarA, cvpgVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                eieuVar = eieuVarA;
                obj = objC;
            } catch (Throwable th2) {
                eieuVar = eieuVarA;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cvpgVar.d;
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
        Integer num = (Integer) obj;
        Integer num2 = this.j;
        int iIntValue = num2.intValue() + 1;
        if (num != null && num.intValue() == iIntValue && !((Boolean) cvow.b.e()).booleanValue()) {
            if (((Boolean) ((cczi) cvox.a.get()).e()).booleanValue()) {
                ((cvox) this.h.b()).a(3);
            } else {
                ((ajhd) this.i.b()).ae(3);
            }
        }
        if (num.intValue() > num2.intValue()) {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        fczl.a(eieuVar, null);
        return boolValueOf;
    }
}
