package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csbh implements eqfw {
    private final csbb a;
    private final fcsu b;
    private final eqeq c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csbh(csbb csbbVar, fcsu fcsuVar, aubq aubqVar, aubq aubqVar2, eqdb eqdbVar, eqeq eqeqVar) {
        csbbVar.getClass();
        aubqVar.getClass();
        aubqVar2.getClass();
        eqdbVar.getClass();
        eqeqVar.getClass();
        this.a = csbbVar;
        this.b = fcsuVar;
        this.c = eqeqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.getClass();
        messageDigest.reset();
        byte[] bytes = str.getBytes(fdfy.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            String str2 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            str2.getClass();
            sb.append(str2);
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(basd basdVar, fcxy fcxyVar) throws Throwable {
        csbf csbfVar;
        Map mapC;
        String str;
        if (fcxyVar instanceof csbf) {
            csbfVar = (csbf) fcxyVar;
            int i = csbfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csbfVar.c = i - Integer.MIN_VALUE;
            } else {
                csbfVar = new csbf(this, fcxyVar);
            }
        }
        Object obj = csbfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csbfVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            String strValueOf = String.valueOf(((cogw) this.b.b()).f().toEpochMilli());
            if (crtr.b()) {
                fcxe fcxeVar = new fcxe();
                fcxeVar.put("timestamp", c(strValueOf));
                eqeq eqeqVar = this.c;
                fcxeVar.put("sender", c(String.valueOf(eqeqVar.b.c).concat(String.valueOf(strValueOf))));
                fcxeVar.put("recipient", c(String.valueOf(eqeqVar.c.c).concat(String.valueOf(strValueOf))));
                mapC = fcwa.b(fcxeVar);
            } else {
                mapC = fcwa.c(new fcti("timestamp", strValueOf));
            }
            csbb csbbVar = this.a;
            csbfVar.d = strValueOf;
            csbfVar.c = 1;
            Object objA = csbbVar.a(basdVar, mapC, csbfVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj = objA;
            str = strValueOf;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = csbfVar.d;
            fctl.b(obj);
        }
        String str2 = (String) obj;
        if (str2 == null) {
            return null;
        }
        ezoh ezohVar = (ezoh) ezoj.a.createBuilder();
        ezohVar.copyOnWrite();
        ((ezoj) ezohVar.instance).b = str2;
        str.getClass();
        ezohVar.copyOnWrite();
        ezoj ezojVar = (ezoj) ezohVar.instance;
        evub evubVar = ezojVar.c;
        if (!evubVar.b) {
            ezojVar.c = evubVar.a();
        }
        ezojVar.c.put("timestamp", str);
        int i3 = true != crtr.b() ? 3 : 4;
        ezohVar.copyOnWrite();
        ((ezoj) ezohVar.instance).d = i3 - 2;
        evsn evsnVarBuild = ezohVar.build();
        evsnVarBuild.getClass();
        return (ezoj) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.eqfw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezpp ezppVar, fcxy fcxyVar) throws Throwable {
        csbg csbgVar;
        Throwable th;
        eieu eieuVar;
        ezpp ezppVar2;
        if (fcxyVar instanceof csbg) {
            csbgVar = (csbg) fcxyVar;
            int i = csbgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csbgVar.c = i - Integer.MIN_VALUE;
            } else {
                csbgVar = new csbg(this, fcxyVar);
            }
        }
        Object obj = csbgVar.a;
        Object obj2 = fcyl.a;
        int i2 = csbgVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(csbgVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("SendMessageRequestHeaderModifier#modifyRequestHeader");
            try {
                if (!crtr.a()) {
                    fczl.a(eieuVarH, null);
                    return ezppVar;
                }
                basd basdVarA = basd.a(this.c.a);
                csbgVar.d = ezppVar;
                csbgVar.e = eieuVarH;
                csbgVar.c = 1;
                Object objA = a(basdVarA, csbgVar);
                if (objA == obj2) {
                    return obj2;
                }
                ezppVar2 = ezppVar;
                eieuVar = eieuVarH;
                obj = objA;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = csbgVar.e;
            ezppVar2 = csbgVar.d;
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
        ezoj ezojVar = (ezoj) obj;
        if (ezojVar == null) {
            fczl.a(eieuVar, null);
            return ezppVar2;
        }
        eyzl eyzlVarA = eyzk.a((ezpo) ezppVar2.toBuilder());
        ezpo ezpoVar = eyzlVarA.a;
        ezpoVar.copyOnWrite();
        ezpp ezppVar3 = (ezpp) ezpoVar.instance;
        ezppVar3.k = ezojVar;
        ezppVar3.b |= 256;
        ezpp ezppVarA = eyzlVarA.a();
        fczl.a(eieuVar, null);
        return ezppVarA;
    }
}
