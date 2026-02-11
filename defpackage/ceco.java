package defpackage;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Map;
import j$.util.Optional;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ceco {
    public static final /* synthetic */ int a = 0;
    private static final Map b;
    private static final eksp c;
    private static final cczi d;
    private final Context e;
    private final Optional f;
    private final Optional g;
    private final cogw h;
    private final crqn i;
    private final cecr j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private exui p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        epnh epnhVar = epnh.WRONG_VERIFICATION_CODE_SELECTED;
        exmt exmtVar = exmt.INTERNAL;
        epnh epnhVar2 = epnh.USER_CANCELED_VERIFICATION;
        exmt exmtVar2 = exmt.ABORTED;
        b = fcwa.g(new fcti(epnh.NONE, exmt.OK), new fcti(epnhVar, exmtVar), new fcti(epnh.VERIFICATION_TIMED_OUT, exmt.DEADLINE_EXCEEDED), new fcti(epnhVar2, exmtVar2), new fcti(epnh.USER_DENIED_VERIFICATION_NOT_ME, exmtVar2), new fcti(epnh.USER_CANCELED_VERIFICATION_ON_WEB, exmtVar2), new fcti(epnh.VERIFICATION_EMOJI_DOWNLOAD_FAILED, exmtVar2), new fcti(epnh.NEW_REQUEST_WHILE_WAITING_FOR_VERIFICATION, exmtVar2), new fcti(epnh.NOT_LATEST_ATTEMPT, exmtVar), new fcti(epnh.REQUEST_COMPLETE_WITH_UNKNOWN_RESULT, exmtVar), new fcti(epnh.VERIFICATION_DATA_SERVICE_NOT_PRESENT, exmtVar), new fcti(epnh.VERIFICATION_INTENTS_NOT_PRESENT, exmtVar), new fcti(epnh.REQUEST_OUT_OF_DATE, exmtVar), new fcti(epnh.REQUEST_NOT_RECEIVED_QUICKLY, exmtVar), new fcti(epnh.UKEY2_MESSAGE_MISSING, exmtVar), new fcti(epnh.UKEY2_ALERT_ERROR, exmtVar), new fcti(epnh.UKEY2_HANDSHAKE_ERROR, exmtVar), new fcti(epnh.UKEY2_OTHER_ERROR, exmtVar), new fcti(epnh.WRONG_UKEY2_MESSAGE_TYPE, exmtVar), new fcti(epnh.CMS_BACKUP_KEY_NOT_FOUND, exmtVar), new fcti(epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, exmtVar));
        c = eksp.c("BugleGDitto");
        d = cdag.f(cdag.b, "request_expiration_timeout_millis", 300000L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ceco(Context context, Optional optional, Optional optional2, cogw cogwVar, crqn crqnVar, cecr cecrVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        context.getClass();
        cogwVar.getClass();
        cecrVar.getClass();
        fcsuVar2.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.e = context;
        this.f = optional;
        this.g = optional2;
        this.h = cogwVar;
        this.i = crqnVar;
        this.j = cecrVar;
        this.k = fcsuVar;
        this.l = fcsuVar2;
        this.m = fcsuVar3;
        this.n = fcsuVar4;
        this.o = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void m(ceco cecoVar, String str, String str2, ewyb ewybVar, Integer num, Integer num2, int i) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        cecoVar.q(str, str2, ewybVar, num, num2, 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Optional r(ceco cecoVar, String str, String str2, epnh epnhVar, ewyb ewybVar, int i, int i2) {
        if ((i2 & 16) != 0) {
            i = 2;
        }
        return cecoVar.n(str, str2, epnhVar, ewybVar, i, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epnh a(cecq cecqVar) {
        cecqVar.getClass();
        switch (cecqVar.ordinal()) {
            case 1:
                ((eksl) c.h()).q("Sending Gaia pairing wrong verification code selected response");
                return epnh.WRONG_VERIFICATION_CODE_SELECTED;
            case 2:
                ((eksl) c.h()).q("Sending Gaia pairing user canceled verification response");
                return epnh.USER_CANCELED_VERIFICATION;
            case 3:
                ((eksl) c.h()).q("Sending Gaia pairing user canceled verification on web response");
                return epnh.USER_CANCELED_VERIFICATION_ON_WEB;
            case 4:
                ((eksl) c.h()).q("Sending Gaia pairing user denied verification response");
                return epnh.USER_DENIED_VERIFICATION_NOT_ME;
            case 5:
                ((eksl) c.j()).q("Sending Gaia pairing emoji downloaded failed response");
                return epnh.VERIFICATION_EMOJI_DOWNLOAD_FAILED;
            case 6:
                ((eksl) c.h()).q("Sending Gaia pairing verification time out response");
                return epnh.VERIFICATION_TIMED_OUT;
            case 7:
                ((eksl) c.h()).q("Sending Gaia pairing success response");
                return epnh.NONE;
            case 8:
                ((eksl) c.h()).q("Sending new request while waiting for verification response");
                return epnh.NEW_REQUEST_WHILE_WAITING_FOR_VERIFICATION;
            default:
                ((eksl) c.j()).q("Sending request complete with unknown result response");
                return epnh.REQUEST_COMPLETE_WITH_UNKNOWN_RESULT;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epnh b(epnf epnfVar) {
        epnfVar.getClass();
        eksp ekspVar = c;
        ekspVar.n().C("Received client finish, attemptId: %s, timestamp: %d", epnfVar.c, epnfVar.e);
        if (fdbq.f(this.j.a.get(), epnfVar.c)) {
            return null;
        }
        ekspVar.n().t("Current attempt(%s) is not the latest attempt, ignoring", epnfVar.c);
        return epnh.NOT_LATEST_ATTEMPT;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epnh c(epnf epnfVar) {
        epnfVar.getClass();
        eksp ekspVar = c;
        ekspVar.n().C("Received client init, attemptId: %s, timestamp: %d", epnfVar.c, epnfVar.e);
        cecr cecrVar = this.j;
        AtomicReference atomicReference = cecrVar.a;
        if (fdbq.f(atomicReference.get(), epnfVar.c)) {
            return null;
        }
        AtomicLong atomicLong = cecrVar.b;
        if (atomicLong.get() >= epnfVar.e) {
            ekspVar.n().t("Current attempt(%s) is not the latest attempt, ignoring", epnfVar.c);
            return epnh.NOT_LATEST_ATTEMPT;
        }
        ekspVar.n().t("Current attempt(%s) is the latest attempt, updating", epnfVar.c);
        atomicReference.set(epnfVar.c);
        atomicLong.set(epnfVar.e);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        cech cechVar;
        if (fcxyVar instanceof cech) {
            cechVar = (cech) fcxyVar;
            int i = cechVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cechVar.c = i - Integer.MIN_VALUE;
            } else {
                cechVar = new cech(this, fcxyVar);
            }
        }
        Object objC = cechVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cechVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = this.i.a((String) bvfd.j.e());
            cechVar.c = 1;
            objC = fdxs.c(listenableFutureA, cechVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        String str = (String) objC;
        str.getClass();
        return new Long(Long.parseLong(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r8v3, types: [bvqv, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        ceci ceciVar;
        SecretKey secretKey;
        if (fcxyVar instanceof ceci) {
            ceciVar = (ceci) fcxyVar;
            int i = ceciVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ceciVar.c = i - Integer.MIN_VALUE;
            } else {
                ceciVar = new ceci(this, fcxyVar);
            }
        }
        Object objC = ceciVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ceciVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarD = this.f.get().d();
            ceciVar.c = 1;
            objC = fdxs.c(eijuVarD, ceciVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Integer num = (Integer) objC;
        byte[] byteArray = null;
        exui exuiVar = null;
        if (num == null || num.intValue() != 1) {
            try {
                exui exuiVar2 = this.p;
                if (exuiVar2 == null) {
                    fdbq.c("handshake");
                    exuiVar2 = null;
                }
                exuiVar2.d();
                exui exuiVar3 = this.p;
                if (exuiVar3 == null) {
                    fdbq.c("handshake");
                    exuiVar3 = null;
                }
                exua exuaVarA = exuiVar3.a();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byteArrayOutputStream.write(1);
                    byteArrayOutputStream.write(exub.a());
                    byteArrayOutputStream.write(exub.a());
                    byteArrayOutputStream.write(((exub) exuaVarA).a.getEncoded());
                    byteArrayOutputStream.write(((exub) exuaVarA).b.getEncoded());
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return new bajj(Arrays.copyOfRange(byteArray, 41, 73), Arrays.copyOfRange(byteArray, 9, 41));
            } catch (exue e2) {
                throw new cect(e2, 3);
            } catch (exuf e3) {
                throw new cect(e3, 2);
            } catch (Exception e4) {
                throw new cect(e4, 1);
            }
        }
        try {
            exui exuiVar4 = this.p;
            if (exuiVar4 == null) {
                fdbq.c("handshake");
                exuiVar4 = null;
            }
            exuiVar4.d();
            exui exuiVar5 = this.p;
            if (exuiVar5 == null) {
                fdbq.c("handshake");
            } else {
                exuiVar = exuiVar5;
            }
            exua exuaVarA2 = exuiVar.a();
            SecretKey secretKey2 = ((exub) exuaVarA2).a;
            if (secretKey2 == null || (secretKey = ((exub) exuaVarA2).b) == null) {
                throw new IllegalStateException("Connection has not been correctly initialized; encode key or decode key is null");
            }
            byte[] encoded = secretKey2.getEncoded();
            byte[] encoded2 = secretKey.getEncoded();
            byte[] bArr = Arrays.hashCode(encoded) < Arrays.hashCode(encoded2) ? encoded : encoded2;
            if (bArr == encoded) {
                encoded = encoded2;
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(exuc.a);
            messageDigest.update(bArr);
            messageDigest.update(encoded);
            byte[] bArrDigest = messageDigest.digest();
            bArrDigest.getClass();
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDigest, "AES");
            Charset charsetForName = Charset.forName("UTF-8");
            charsetForName.getClass();
            byte[] bytes = "Ditto salt 1".getBytes(charsetForName);
            bytes.getClass();
            Charset charsetForName2 = Charset.forName("UTF-8");
            charsetForName2.getClass();
            byte[] bytes2 = "Ditto info 1".getBytes(charsetForName2);
            bytes2.getClass();
            byte[] bArrA = exvb.a(secretKeySpec, bytes, bytes2);
            Charset charsetForName3 = Charset.forName("UTF-8");
            charsetForName3.getClass();
            byte[] bytes3 = "Ditto salt 2".getBytes(charsetForName3);
            bytes3.getClass();
            Charset charsetForName4 = Charset.forName("UTF-8");
            charsetForName4.getClass();
            byte[] bytes4 = "Ditto info 2".getBytes(charsetForName4);
            bytes4.getClass();
            fcti fctiVar = new fcti(bArrA, exvb.a(secretKeySpec, bytes3, bytes4));
            return new bajj((byte[]) fctiVar.a, (byte[]) fctiVar.b);
        } catch (exue e5) {
            throw new cect(e5, 3);
        } catch (exuf e6) {
            throw new cect(e6, 2);
        } catch (Exception e7) {
            throw new cect(e7, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v3, types: [bvqv, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        cecj cecjVar;
        if (fcxyVar instanceof cecj) {
            cecjVar = (cecj) fcxyVar;
            int i = cecjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cecjVar.c = i - Integer.MIN_VALUE;
            } else {
                cecjVar = new cecj(this, fcxyVar);
            }
        }
        Object objC = cecjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cecjVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarC = this.f.get().c();
            cecjVar.c = 1;
            objC = fdxs.c(eijuVarC, cecjVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        bvqq bvqqVar = (bvqq) objC;
        if (bvqqVar == null) {
            return null;
        }
        int iOrdinal = bvqqVar.ordinal();
        if (iOrdinal == 5) {
            return epnh.USER_CANCELED_VERIFICATION;
        }
        if (iOrdinal == 10) {
            return epnh.USER_DENIED_VERIFICATION_NOT_ME;
        }
        if (iOrdinal == 11) {
            return epnh.USER_CANCELED_VERIFICATION_ON_WEB;
        }
        ((eksl) c.j()).q("Expected a user cancel event, but found none.");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v3, types: [bvqv, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cect cectVar, fcxy fcxyVar) throws Throwable {
        ceck ceckVar;
        if (fcxyVar instanceof ceck) {
            ceckVar = (ceck) fcxyVar;
            int i = ceckVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ceckVar.c = i - Integer.MIN_VALUE;
            } else {
                ceckVar = new ceck(this, fcxyVar);
            }
        }
        Object obj = ceckVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ceckVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eiju eijuVarG = this.f.get().g(bvqq.ERROR_UKEY2);
            ceckVar.d = cectVar;
            ceckVar.c = 1;
            if (fdxs.c(eijuVarG, ceckVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cectVar = ceckVar.d;
            fctl.b(obj);
        }
        this.j.b(cecq.j);
        int i3 = cectVar.a;
        int i4 = i3 - 1;
        if (i3 == 0) {
            throw null;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                ((eksl) ((eksl) c.j()).g(cectVar)).q("OTHER_EXCEPTION");
                return new fcti(epnh.UKEY2_OTHER_ERROR, null);
            }
            ((eksl) ((eksl) c.j()).g(cectVar)).q("HANDSHAKE_EXCEPTION");
            return new fcti(epnh.UKEY2_HANDSHAKE_ERROR, null);
        }
        ((eksl) ((eksl) c.j()).g(cectVar)).q("ALERT_EXCEPTION");
        exuv exuvVar = (exuv) exuy.a.createBuilder();
        exuvVar.copyOnWrite();
        exuy exuyVar = (exuy) exuvVar.instance;
        exuyVar.c = 1;
        exuyVar.b |= 1;
        Throwable cause = cectVar.getCause();
        cause.getClass();
        evqs evqsVarX = evqs.x(((exuf) cause).a.toByteArray());
        exuvVar.copyOnWrite();
        exuy exuyVar2 = (exuy) exuvVar.instance;
        exuyVar2.b = 2 | exuyVar2.b;
        exuyVar2.d = evqsVarX;
        evsn evsnVarBuild = exuvVar.build();
        evsnVarBuild.getClass();
        return new fcti(epnh.UKEY2_ALERT_ERROR, (exuy) evsnVarBuild);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(long j, epnf epnfVar, fcxy fcxyVar) throws Throwable {
        cecm cecmVar;
        if (fcxyVar instanceof cecm) {
            cecmVar = (cecm) fcxyVar;
            int i = cecmVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cecmVar.d = i - Integer.MIN_VALUE;
            } else {
                cecmVar = new cecm(this, fcxyVar);
            }
        }
        Object objD = cecmVar.b;
        Object obj = fcyl.a;
        int i2 = cecmVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            if (this.f.isEmpty()) {
                c.n().q("verificationDataService is not present");
                return epnh.VERIFICATION_DATA_SERVICE_NOT_PRESENT;
            }
            if (this.g.isEmpty()) {
                c.n().q("pairingVerificationIntents is not present");
                return epnh.VERIFICATION_INTENTS_NOT_PRESENT;
            }
            cecmVar.e = epnfVar;
            cecmVar.a = j;
            cecmVar.d = 1;
            objD = d(cecmVar);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = cecmVar.a;
            epnfVar = cecmVar.e;
            fctl.b(objD);
        }
        long jLongValue = ((Number) objD).longValue() - epnfVar.e;
        cczi ccziVar = d;
        if (jLongValue > ((Number) ccziVar.e()).longValue()) {
            c.n().s("received the request initiated %s ms ago, ignoring", jLongValue);
            return epnh.REQUEST_OUT_OF_DATE;
        }
        if (j > ((Number) ccziVar.e()).longValue() * 1000) {
            c.n().s("The age %s ms of the message is too old, ignoring", j / 1000);
            return epnh.REQUEST_NOT_RECEIVED_QUICKLY;
        }
        if ((epnfVar.b & 2) != 0) {
            return null;
        }
        ((eksl) c.j()).q("The Ukey2Message is missing");
        return epnh.UKEY2_MESSAGE_MISSING;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v3, types: [bvqv, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(byte[] bArr, fcxy fcxyVar) throws Throwable {
        cecn cecnVar;
        if (fcxyVar instanceof cecn) {
            cecnVar = (cecn) fcxyVar;
            int i = cecnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cecnVar.c = i - Integer.MIN_VALUE;
            } else {
                cecnVar = new cecn(this, fcxyVar);
            }
        }
        Object objC = cecnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cecnVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarH = this.f.get().h(eldz.e.j(bArr));
            cecnVar.c = 1;
            objC = fdxs.c(eijuVarH, cecnVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        if (!((cqba) this.k.b()).a) {
            c.n().q("Show verification prompt notification");
            bvsh bvshVar = (bvsh) this.o.b();
            if (bvshVar.d.a()) {
                auvw.c(bvshVar.e, fcyi.a, fdjz.a, new bvsg(bvshVar, null));
            } else {
                ((bvio) bvshVar.a.b()).w(2, (String) ((cecr) bvshVar.b.b()).a.get(), ewyb.SHOW_VERIFICATION_PROMPT_NOTIFICATION);
            }
            ((cgbn) this.l.b()).t();
        }
        c.n().q("Try launch verification prompt");
        bvsh bvshVar2 = (bvsh) this.o.b();
        if (bvshVar2.d.a()) {
            auvw.c(bvshVar2.e, fcyi.a, fdjz.a, new bvsc(bvshVar2, null));
        } else {
            ((bvio) bvshVar2.a.b()).w(2, (String) ((cecr) bvshVar2.b.b()).a.get(), ewyb.ATTEMPT_TO_LAUNCH_VERIFICATION_PROMPT);
        }
        Optional optional = this.g;
        ((cyta) optional.get()).a(this.e, 2);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(String str) {
        boolean zBooleanValue;
        str.getClass();
        cecr cecrVar = this.j;
        synchronized (cecrVar.c) {
            Boolean bool = (Boolean) cecrVar.d.get(str);
            zBooleanValue = bool != null ? bool.booleanValue() : false;
        }
        if (zBooleanValue) {
            c.n().t("Received duplicated request (%s), ignoring", str);
            return true;
        }
        cecr cecrVar2 = this.j;
        synchronized (cecrVar2.c) {
            if (str.length() > 0) {
                cecrVar2.d.put(str, true);
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] k(exuy exuyVar) throws cect {
        byte[] bArr;
        exuyVar.getClass();
        try {
            exug exugVar = exug.a;
            exui exuiVar = new exui(exugVar);
            this.p = exuiVar;
            exuiVar.b(exuyVar.toByteArray());
            exui exuiVar2 = this.p;
            if (exuiVar2 == null) {
                fdbq.c("handshake");
                exuiVar2 = null;
            }
            int i = exuiVar2.f;
            int i2 = i - 1;
            if (i == 0) {
                throw null;
            }
            if (i2 == 0) {
                exup exupVar = (exup) exus.a.createBuilder();
                exupVar.copyOnWrite();
                exus exusVar = (exus) exupVar.instance;
                exusVar.b |= 1;
                exusVar.c = 1;
                evqs evqsVarX = evqs.x(exui.e());
                exupVar.copyOnWrite();
                exus exusVar2 = (exus) exupVar.instance;
                exusVar2.b |= 2;
                exusVar2.d = evqsVarX;
                exupVar.copyOnWrite();
                exus exusVar3 = (exus) exupVar.instance;
                exusVar3.b = 4 | exusVar3.b;
                exusVar3.f = "AES_256_CBC-HMAC_SHA256";
                HashMap map = exuiVar2.a;
                if (!map.containsKey(exugVar)) {
                    byte[] byteArray = exvc.a(exuiVar2.c.getPublic()).toByteArray();
                    exun exunVar = (exun) exuo.a.createBuilder();
                    evqs evqsVarX2 = evqs.x(byteArray);
                    exunVar.copyOnWrite();
                    exuo exuoVar = (exuo) exunVar.instance;
                    exuoVar.b |= 1;
                    exuoVar.c = evqsVarX2;
                    map.put(exugVar, exuiVar2.h(5, ((exuo) exunVar.build()).toByteArray()));
                }
                exuq exuqVar = (exuq) exur.a.createBuilder();
                exuqVar.copyOnWrite();
                exur exurVar = (exur) exuqVar.instance;
                exurVar.c = 100;
                exurVar.b |= 1;
                evqs evqsVarX3 = evqs.x(exuiVar2.f((byte[]) map.get(exugVar)));
                exuqVar.copyOnWrite();
                exur exurVar2 = (exur) exuqVar.instance;
                exurVar2.b |= 2;
                exurVar2.d = evqsVarX3;
                exur exurVar3 = (exur) exuqVar.build();
                exupVar.copyOnWrite();
                exus exusVar4 = (exus) exupVar.instance;
                exurVar3.getClass();
                evtg evtgVar = exusVar4.e;
                if (!evtgVar.c()) {
                    exusVar4.e = evsn.mutableCopy(evtgVar);
                }
                exusVar4.e.add(exurVar3);
                exuiVar2.d = exuiVar2.h(3, ((exus) exupVar.build()).toByteArray());
                exuiVar2.f = 2;
                bArr = exuiVar2.d;
            } else if (i2 == 2) {
                HashMap map2 = exuiVar2.a;
                exug exugVar2 = exuiVar2.b;
                if (!map2.containsKey(exugVar2)) {
                    exuiVar2.c(a.I(exugVar2, "Client state is CLIENT_AFTER_SERVER_INIT, and cipher is ", ", but no corresponding raw client finished message has been generated"));
                }
                exuiVar2.f = 7;
                bArr = (byte[]) map2.get(exugVar2);
            } else {
                if (i2 != 4) {
                    exuiVar2.c("Cannot get next message in state: ".concat(exuh.a(i)));
                    throw new AssertionError();
                }
                exuz exuzVar = (exuz) exva.a.createBuilder();
                exuzVar.copyOnWrite();
                exva exvaVar = (exva) exuzVar.instance;
                exvaVar.b |= 1;
                exvaVar.c = 1;
                evqs evqsVarX4 = evqs.x(exui.e());
                exuzVar.copyOnWrite();
                exva exvaVar2 = (exva) exuzVar.instance;
                exvaVar2.b |= 2;
                exvaVar2.d = evqsVarX4;
                int i3 = exuiVar2.b.b;
                exuzVar.copyOnWrite();
                exva exvaVar3 = (exva) exuzVar.instance;
                int i4 = i3 - 1;
                if (i3 == 0) {
                    throw null;
                }
                exvaVar3.e = i4;
                exvaVar3.b |= 4;
                evqs byteString = exvc.a(exuiVar2.c.getPublic()).toByteString();
                exuzVar.copyOnWrite();
                exva exvaVar4 = (exva) exuzVar.instance;
                exvaVar4.b |= 8;
                exvaVar4.f = byteString;
                exuiVar2.e = exuiVar2.h(4, ((exva) exuzVar.build()).toByteArray());
                exuiVar2.f = 6;
                bArr = exuiVar2.e;
            }
            bArr.getClass();
            return bArr;
        } catch (exue e) {
            throw new cect(e, 3);
        } catch (exuf e2) {
            throw new cect(e2, 2);
        } catch (Exception e3) {
            throw new cect(e3, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] l(exuy exuyVar) throws cect {
        exuyVar.getClass();
        try {
            exui exuiVar = this.p;
            exui exuiVar2 = null;
            if (exuiVar == null) {
                fdbq.c("handshake");
                exuiVar = null;
            }
            exuiVar.b(exuyVar.toByteArray());
            exui exuiVar3 = this.p;
            if (exuiVar3 == null) {
                fdbq.c("handshake");
            } else {
                exuiVar2 = exuiVar3;
            }
            byte[] bArrG = exuiVar2.g();
            bArrG.getClass();
            return bArrG;
        } catch (exue e) {
            throw new cect(e, 3);
        } catch (exuf e2) {
            throw new cect(e2, 2);
        } catch (Exception e3) {
            throw new cect(e3, 1);
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: epnj.a(epng):epni */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional n(String str, String str2, epnh epnhVar, ewyb ewybVar, int i, exuy exuyVar) {
        str.getClass();
        str2.getClass();
        epnhVar.getClass();
        ewybVar.getClass();
        if (i == 0) {
            throw null;
        }
        if (epnhVar == epnh.USER_CANCELED_VERIFICATION_ON_WEB) {
            ewybVar = ewyb.CREATE_GAIA_PAIRING_CANCELED;
        }
        exmt exmtVar = (exmt) Map.EL.getOrDefault(b, epnhVar, exmt.UNKNOWN);
        ((bvio) this.n.b()).t(ewybVar, i, str2, str, epnhVar, exmtVar);
        epng epngVar = (epng) epni.a.createBuilder();
        epngVar.getClass();
        if (exuyVar != null) {
            epnj.h(exuyVar, epngVar);
        }
        epnj.f(str, epngVar);
        epnj.d(epnhVar, epngVar);
        epnj.g(exmtVar, epngVar);
        return Optional.of(epnj.a(epngVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v1, types: [bvqv, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(epnf epnfVar, int i, fcxy fcxyVar) throws Throwable {
        cecl ceclVar;
        int i2;
        int i3;
        if (fcxyVar instanceof cecl) {
            ceclVar = (cecl) fcxyVar;
            int i4 = ceclVar.e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ceclVar.e = i4 - Integer.MIN_VALUE;
            } else {
                ceclVar = new cecl(this, fcxyVar);
            }
        }
        Object obj = ceclVar.c;
        fcyl fcylVar = fcyl.a;
        int i5 = ceclVar.e;
        if (i5 == 0) {
            fctl.b(obj);
            int iG = fddu.g(1, epnfVar.g);
            eksp ekspVar = c;
            ((eksl) ekspVar.h()).r("verificationCodeRevision: %s", iG);
            int iG2 = fddu.g(1, epnfVar.h);
            ((eksl) ekspVar.h()).r("confirmedKeyDerivation: %s", iG2);
            eiju eijuVarL = this.f.get().l(this.h.f().toEpochMilli(), iG, iG2, i);
            ceclVar.a = iG;
            ceclVar.b = iG2;
            ceclVar.e = 1;
            if (fdxs.c(eijuVarL, ceclVar) == fcylVar) {
                return fcylVar;
            }
            i2 = iG;
            i3 = iG2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = ceclVar.b;
            i2 = ceclVar.a;
            fctl.b(obj);
        }
        return new fcti(new Integer(i2), new Integer(i3));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(String str, String str2, ewyb ewybVar, int i, int i2, int i3) {
        str2.getClass();
        ewybVar.getClass();
        ((bvio) this.n.b()).s(ewybVar, i3, str2, str, Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(String str, String str2, ewyb ewybVar, Integer num, Integer num2, int i) {
        str.getClass();
        str2.getClass();
        ewybVar.getClass();
        ((bvio) this.n.b()).u(ewybVar, i, str2, str, num, num2);
    }
}
