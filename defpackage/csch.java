package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csch {
    public final csny a;
    public final fdkf b;
    public final fdkf c;
    public final fdkf d;
    public final fdap e;
    public final Integer f;
    public final cskl g;
    public final MessageIdType h;
    public final csnz i;
    public final ConversationIdType j;
    public final csnx k;
    public final String l;
    public final int m;
    public final boolean n;
    public final String o;
    public final boolean p;
    public final cspo q;
    public final cspj r;
    private final MessageCoreData s;
    private final fdkf t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csch(MessageCoreData messageCoreData, cspj cspjVar, csny csnyVar, fdkf fdkfVar, fdkf fdkfVar2, fdkf fdkfVar3, fdkf fdkfVar4, fdap fdapVar, Integer num, cskl csklVar) {
        messageCoreData.getClass();
        this.s = messageCoreData;
        this.r = cspjVar;
        this.a = csnyVar;
        this.b = fdkfVar;
        this.c = fdkfVar2;
        this.t = fdkfVar3;
        this.d = fdkfVar4;
        this.e = fdapVar;
        this.f = num;
        this.g = csklVar;
        this.h = cspjVar.c;
        this.i = cspjVar.d;
        this.j = cspjVar.e;
        this.k = cspjVar.f;
        this.l = cspjVar.b;
        this.m = cspjVar.g;
        this.n = cspjVar.h;
        this.o = cspjVar.i;
        this.q = cspjVar.k;
        this.p = csds.a().booleanValue() ? cspjVar.j : messageCoreData.dj();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cscc csccVar;
        csod csodVar;
        if (fcxyVar instanceof cscc) {
            csccVar = (cscc) fcxyVar;
            int i = csccVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csccVar.c = i - Integer.MIN_VALUE;
            } else {
                csccVar = new cscc(this, fcxyVar);
            }
        }
        Object obj = csccVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csccVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            csod csodVar2 = csod.a;
            csccVar.d = csodVar2;
            csccVar.c = 1;
            Object objC = this.t.c(csccVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            csodVar = csodVar2;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            csodVar = csccVar.d;
            fctl.b(obj);
        }
        return csodVar.a((alqm) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cscd cscdVar;
        if (fcxyVar instanceof cscd) {
            cscdVar = (cscd) fcxyVar;
            int i = cscdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cscdVar.c = i - Integer.MIN_VALUE;
            } else {
                cscdVar = new cscd(this, fcxyVar);
            }
        }
        Object objC = cscdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cscdVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fdkf fdkfVar = this.c;
            cscdVar.c = 1;
            objC = fdkfVar.c(cscdVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        csoc csocVar = (csoc) objC;
        if (csocVar != null) {
            return csocVar.e();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        csce csceVar;
        if (fcxyVar instanceof csce) {
            csceVar = (csce) fcxyVar;
            int i = csceVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csceVar.c = i - Integer.MIN_VALUE;
            } else {
                csceVar = new csce(this, fcxyVar);
            }
        }
        Object objC = csceVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csceVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fdkf fdkfVar = this.c;
            csceVar.c = 1;
            objC = fdkfVar.c(csceVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        csoc csocVar = (csoc) objC;
        if (csocVar != null) {
            return csocVar.f();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        cscf cscfVar;
        if (fcxyVar instanceof cscf) {
            cscfVar = (cscf) fcxyVar;
            int i = cscfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cscfVar.c = i - Integer.MIN_VALUE;
            } else {
                cscfVar = new cscf(this, fcxyVar);
            }
        }
        Object objC = cscfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cscfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fdkf fdkfVar = this.c;
            cscfVar.c = 1;
            objC = fdkfVar.c(cscfVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        csoc csocVar = (csoc) objC;
        if (csocVar != null) {
            return csocVar.a();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (r7 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        cscg cscgVar;
        fdkf fdkfVarG;
        if (fcxyVar instanceof cscg) {
            cscgVar = (cscg) fcxyVar;
            int i = cscgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cscgVar.c = i - Integer.MIN_VALUE;
            } else {
                cscgVar = new cscg(this, fcxyVar);
            }
        }
        Object objC = cscgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cscgVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            fdkf fdkfVar = this.c;
            cscgVar.c = 1;
            objC = fdkfVar.c(cscgVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            if (((Boolean) objC).booleanValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        fctl.b(objC);
        csoc csocVar = (csoc) objC;
        if (csocVar != null && (fdkfVarG = csocVar.g()) != null) {
            cscgVar.c = 2;
            objC = fdkfVarG.c(cscgVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof csch)) {
            return false;
        }
        csch cschVar = (csch) obj;
        return fdbq.f(this.s, cschVar.s) && fdbq.f(this.r, cschVar.r) && fdbq.f(this.a, cschVar.a) && fdbq.f(this.b, cschVar.b) && fdbq.f(this.c, cschVar.c) && fdbq.f(this.t, cschVar.t) && fdbq.f(this.d, cschVar.d) && fdbq.f(this.e, cschVar.e) && fdbq.f(this.f, cschVar.f) && fdbq.f(this.g, cschVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.s.hashCode() * 31) + this.r.hashCode();
        csny csnyVar = this.a;
        int iHashCode2 = ((((((((((((iHashCode * 31) + (csnyVar == null ? 0 : csnyVar.hashCode())) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.t.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        Integer num = this.f;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        cskl csklVar = this.g;
        return iHashCode3 + (csklVar != null ? csklVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "IncomingMessageSpamCheckParams(messageCoreData=" + this.s + ", message=" + this.r + ", conversation=" + this.a + ", precheckResult=" + this.b + ", participant=" + this.c + ", selfMessagingIdentity=" + this.t + ", senderDestinationType=" + this.d + ", getArchiveStatus=" + this.e + ", rcsHeaderSpamVerdict=" + this.f + ", rcsSpamIndicator=" + this.g + ")";
    }
}
