package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityIdImpl;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.common.util.concurrent.ListenableFuture;
import j$.lang.Iterable$EL;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cehg {
    public final fcsu A;
    public final fcsu B;
    public final fcsu C;
    public final apri D;
    public final fcsu E;
    public final fcsu F;
    public final aqac G;
    public final fcsu H;
    public final apvf I;
    private final eosc K;
    private final cphu L;
    private final cqsu M;
    private final bbhi N;
    private final Optional O;
    private final bafp P;
    private final cqbm Q;
    private final cqmz R;
    private final fcsu S;
    private final fcsu T;
    private final bvkr U;
    private final ajnf V;
    private final cmuq W;
    private final aofc X;
    private final afhk Y;
    private final Optional Z;
    private final fcsu ab;
    private final eygg ac;
    private final int ad;
    private final fcsu af;
    private final fcsu ag;
    private final fcsu ah;
    private final fcsu ai;
    private final aqoy aj;
    private final fcsu ak;
    private final fcsu al;
    private final aqad am;
    private final fcsu an;
    private final fcsu ao;
    private final arta ap;
    private cub aq;
    public final Context h;
    public final eosc i;
    public final eygg j;
    public final eygg k;
    public final eygg l;
    public final cogw m;
    public final fcsu n;
    public final crqv o;
    public final chwq p;
    public final crny q;
    public final cqbm r;
    public final ceox s;
    public final crtn t;
    public final Optional u;
    public final bvur w;
    public final awhr y;
    public final fcsu z;
    public static final cqce a = cqce.g("BugleNetwork", "NetworkUtils");
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/net/NetworkUtils");
    private static final cczi J = cdag.e(cdag.b, "ditto_thumbnail_size", 100);
    public static final cczi c = cdag.e(cdag.b, "ditto_thumbnail_quality", 0);
    public static final cczi d = cdag.e(cdag.b, "ditto_upload_thread_count", 3);
    public static final cczi e = cdag.e(cdag.b, "ditto_download_thread_count", 5);
    public static final cczi f = cdag.e(cdag.b, "ditto_last_fcm_downgrade_day_limit", 7);
    public static final ekfk g = ekfk.b(bvdk.UNARCHIVED, eowr.ACTIVE, bvdk.ARCHIVED, eowr.ARCHIVED, bvdk.KEEP_ARCHIVED, eowr.KEEP_ARCHIVED, bvdk.SPAM_FOLDER, eowr.SPAM_FOLDER, bvdk.BLOCKED_FOLDER, eowr.BLOCKED_FOLDER, bvdk.CROSS_COUNTRY_FOLDER, eowr.CROSS_COUNTRY_FOLDER);
    private final Object ae = new Object();
    private final ejxr aa = ejxx.a(new ejxr() { // from class: cegy
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.ejxr
        public final Object get() {
            return cqdp.a("DittoUpload", ((Integer) cehg.d.e()).intValue(), 1);
        }
    });
    public final ejxr v = ejxx.a(new ejxr() { // from class: cegz
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.ejxr
        public final Object get() {
            return cqdp.a("DittoDownload", ((Integer) cehg.e.e()).intValue(), 1);
        }
    });
    public final Bitmap.CompressFormat x = Bitmap.CompressFormat.JPEG;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cehg(Context context, eosc eoscVar, eosc eoscVar2, cphu cphuVar, cqsu cqsuVar, eygg eyggVar, eygg eyggVar2, eygg eyggVar3, bbhi bbhiVar, Optional optional, cogw cogwVar, fcsu fcsuVar, bafp bafpVar, cqbm cqbmVar, cqmz cqmzVar, crqv crqvVar, chwq chwqVar, fcsu fcsuVar2, fcsu fcsuVar3, crny crnyVar, cqbm cqbmVar2, bvkr bvkrVar, ajnf ajnfVar, cmuq cmuqVar, ceox ceoxVar, crtn crtnVar, Optional optional2, aofc aofcVar, afhk afhkVar, Optional optional3, eygg eyggVar4, bvur bvurVar, fcsu fcsuVar4, awhr awhrVar, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, apri apriVar, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, aqoy aqoyVar, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, arta artaVar, aqad aqadVar, apvf apvfVar, aqac aqacVar, fcsu fcsuVar19) {
        this.h = context;
        this.K = eoscVar;
        this.i = eoscVar2;
        this.L = cphuVar;
        this.M = cqsuVar;
        this.j = eyggVar;
        this.k = eyggVar2;
        this.l = eyggVar3;
        this.N = bbhiVar;
        this.O = optional;
        this.m = cogwVar;
        this.n = fcsuVar;
        this.P = bafpVar;
        this.Q = cqbmVar;
        this.R = cqmzVar;
        this.o = crqvVar;
        this.p = chwqVar;
        this.S = fcsuVar2;
        this.T = fcsuVar3;
        this.q = crnyVar;
        this.r = cqbmVar2;
        this.U = bvkrVar;
        this.V = ajnfVar;
        this.W = cmuqVar;
        this.s = ceoxVar;
        this.t = crtnVar;
        this.u = optional2;
        this.X = aofcVar;
        this.Y = afhkVar;
        this.Z = optional3;
        this.ac = eyggVar4;
        this.af = fcsuVar5;
        this.ah = fcsuVar10;
        this.E = fcsuVar11;
        this.ao = fcsuVar15;
        this.ap = artaVar;
        this.I = apvfVar;
        this.w = bvurVar;
        this.ab = fcsuVar4;
        this.A = fcsuVar7;
        this.B = fcsuVar8;
        this.C = fcsuVar12;
        this.F = fcsuVar14;
        this.ak = fcsuVar18;
        this.al = fcsuVar17;
        this.am = aqadVar;
        this.G = aqacVar;
        this.ad = context.getResources().getDimensionPixelSize(R.dimen.ditto_icon_size);
        this.y = awhrVar;
        this.z = fcsuVar6;
        this.D = apriVar;
        this.ag = fcsuVar9;
        this.ai = fcsuVar13;
        this.aj = aqoyVar;
        this.H = fcsuVar16;
        this.an = fcsuVar19;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[LOOP:1: B:15:0x004d->B:65:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void J(Uri uri, bafo bafoVar, eowi eowiVar) {
        char c2;
        boolean zEquals;
        List<String> listW = cpbr.w(uri);
        if (listW.size() > 1) {
            ArrayList arrayListC = bafoVar.c();
            int i = 0;
            for (String str : listW) {
                String strT = cpbr.t(Uri.parse(str));
                if (Objects.equals(strT, "o")) {
                    eowiVar.b("_isBlocked");
                } else if (Objects.equals(strT, "p")) {
                    eowiVar.b("_isSpam");
                } else {
                    int size = arrayListC.size();
                    int i2 = 0;
                    while (i2 < size) {
                        ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) arrayListC.get(i2);
                        String strT2 = bindData.T();
                        Uri uri2 = Uri.parse(str);
                        String strT3 = cpbr.t(uri2);
                        if (!TextUtils.isEmpty(strT2)) {
                            int iHashCode = strT3.hashCode();
                            if (iHashCode == 100) {
                                if (strT3.equals("d")) {
                                    c2 = 2;
                                }
                                if (c2 != 0) {
                                }
                            } else if (iHashCode != 108) {
                                c2 = (iHashCode == 114 && strT3.equals("r")) ? (char) 0 : (char) 65535;
                                if (c2 != 0) {
                                    zEquals = (c2 == 1 || c2 == 2) ? Objects.equals(strT2, cpbr.C(uri2)) : false;
                                    i2++;
                                    if (!zEquals) {
                                        eowiVar.b(bindData.R());
                                    }
                                } else {
                                    Uri uriN = cpbr.n(uri2);
                                    if (uriN != null && Objects.equals(strT2, cpbr.C(uriN))) {
                                        zEquals = true;
                                    }
                                    i2++;
                                    if (!zEquals) {
                                    }
                                }
                            } else {
                                if (strT3.equals("l")) {
                                    c2 = 1;
                                }
                                if (c2 != 0) {
                                }
                            }
                        }
                    }
                }
                i++;
            }
            if (i != listW.size()) {
                eowiVar.copyOnWrite();
                eowm eowmVar = (eowm) eowiVar.instance;
                eowm eowmVar2 = eowm.a;
                eowmVar.s = evsn.emptyProtobufList();
                int iMin = Math.min(arrayListC.size(), listW.size());
                if (arrayListC.size() > 4) {
                    iMin = 4;
                }
                for (int i3 = 0; i3 < iMin; i3++) {
                    eowiVar.b(((ParticipantsTable.BindData) arrayListC.get(i3)).R());
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Uri K(MessagePartCoreData messagePartCoreData) {
        Uri uriT = messagePartCoreData.t();
        return uriT == null ? messagePartCoreData.x() : uriT;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ehqu L(Uri uri) {
        return ehqs.a(this.h).b().D(rha.c).ai().q((rtj) new rtj().F(rok.b)).i(uri);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final epbe M(baea baeaVar, MessagePartCoreData messagePartCoreData, epbd epbdVar) {
        epbc epbcVar = (epbc) epbe.a.createBuilder();
        epbcVar.copyOnWrite();
        ((epbe) epbcVar.instance).c = epbdVar.a();
        String strN = messagePartCoreData.N();
        if (!TextUtils.isEmpty(strN) && !messagePartCoreData.ba()) {
            epbcVar.copyOnWrite();
            epbe epbeVar = (epbe) epbcVar.instance;
            strN.getClass();
            epbeVar.d = strN;
        }
        boolean zAT = messagePartCoreData.aT();
        epbcVar.copyOnWrite();
        ((epbe) epbcVar.instance).i = zAT;
        String strQ = messagePartCoreData.Q();
        if (!TextUtils.isEmpty(strQ) && !messagePartCoreData.bb()) {
            epbcVar.copyOnWrite();
            epbe epbeVar2 = (epbe) epbcVar.instance;
            strQ.getClass();
            epbeVar2.j = strQ;
        }
        boolean zAU = messagePartCoreData.aU();
        epbcVar.copyOnWrite();
        ((epbe) epbcVar.instance).k = zAU;
        if (TextUtils.isEmpty(messagePartCoreData.U())) {
            Uri uriV = messagePartCoreData.v();
            String lastPathSegment = uriV == null ? "" : uriV.getLastPathSegment();
            if (TextUtils.isEmpty(lastPathSegment)) {
                Uri uriT = messagePartCoreData.t();
                String lastPathSegment2 = uriT != null ? uriT.getLastPathSegment() : "";
                if (!TextUtils.isEmpty(lastPathSegment2)) {
                    epbcVar.copyOnWrite();
                    epbe epbeVar3 = (epbe) epbcVar.instance;
                    lastPathSegment2.getClass();
                    epbeVar3.e = lastPathSegment2;
                }
            } else {
                epbcVar.copyOnWrite();
                epbe epbeVar4 = (epbe) epbcVar.instance;
                lastPathSegment.getClass();
                epbeVar4.e = lastPathSegment;
            }
        } else {
            String strU = messagePartCoreData.U();
            epbcVar.copyOnWrite();
            epbe epbeVar5 = (epbe) epbcVar.instance;
            strU.getClass();
            epbeVar5.e = strU;
        }
        if (baja.c(messagePartCoreData.bF())) {
            byte[] bArrBF = messagePartCoreData.bF();
            bArrBF.getClass();
            evqs evqsVarX = evqs.x(bArrBF);
            epbcVar.copyOnWrite();
            ((epbe) epbcVar.instance).l = evqsVarX;
        }
        if (baja.c(messagePartCoreData.bE())) {
            byte[] bArrBE = messagePartCoreData.bE();
            bArrBE.getClass();
            evqs evqsVarX2 = evqs.x(bArrBE);
            epbcVar.copyOnWrite();
            ((epbe) epbcVar.instance).m = evqsVarX2;
        }
        if (messagePartCoreData.bj() || messagePartCoreData.bx()) {
            int iC = messagePartCoreData.c();
            int iB = messagePartCoreData.b();
            Uri uriT2 = messagePartCoreData.t();
            if (messagePartCoreData.bj() && ((iC < 0 || iB < 0) && uriT2 != null)) {
                Rect rectG = this.M.g(uriT2, messagePartCoreData.R());
                int iWidth = rectG.width();
                iB = rectG.height();
                iC = iWidth;
            }
            if (iC >= 0 && iB >= 0) {
                epdn epdnVar = (epdn) epdo.a.createBuilder();
                epdnVar.copyOnWrite();
                ((epdo) epdnVar.instance).b = iC;
                epdnVar.copyOnWrite();
                ((epdo) epdnVar.instance).c = iB;
                epbcVar.copyOnWrite();
                epbe epbeVar6 = (epbe) epbcVar.instance;
                epdo epdoVar = (epdo) epdnVar.build();
                epdoVar.getClass();
                epbeVar6.g = epdoVar;
                epbeVar6.b |= 1;
            }
            evqs evqsVarW = w(messagePartCoreData);
            if (evqsVarW != null && evqsVarW.d() > 0) {
                epbcVar.copyOnWrite();
                ((epbe) epbcVar.instance).h = evqsVarW;
            }
        }
        if (messagePartCoreData.k() > -1) {
            long jK = messagePartCoreData.k();
            epbcVar.copyOnWrite();
            ((epbe) epbcVar.instance).n = jK;
        }
        if (messagePartCoreData.l() > 0) {
            long jL = messagePartCoreData.l();
            epbcVar.copyOnWrite();
            ((epbe) epbcVar.instance).f = jL;
        } else if (messagePartCoreData.p() > 0) {
            long jP = messagePartCoreData.p();
            epbcVar.copyOnWrite();
            ((epbe) epbcVar.instance).f = jP;
        } else if (baeaVar.g.size() == 1) {
            long j = baeaVar.j();
            epbcVar.copyOnWrite();
            ((epbe) epbcVar.instance).f = j;
        }
        String strR = messagePartCoreData.R();
        if (strR != null) {
            epbcVar.copyOnWrite();
            ((epbe) epbcVar.instance).o = strR;
        }
        return (epbe) epbcVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void N(cehf cehfVar) throws GeneralSecurityException {
        if (cehfVar.ordinal() != 0) {
            throw new GeneralSecurityException("Attachment encryption strategy not recognized.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static evqs x(evqs evqsVar, bajj bajjVar) throws IllegalStateException, GeneralSecurityException {
        ejwl.b(!evqsVar.H(), "unencryptedData should not be null or empty");
        ejwl.b(true, "keys should not be null");
        try {
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            byte[] bArr2 = bajjVar.d;
            bArr2.getClass();
            cipher.init(1, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(bArr));
            byte[] bArrDoFinal = cipher.doFinal(evqsVar.I());
            Mac mac = Mac.getInstance("HmacSHA256");
            byte[] bArr3 = bajjVar.e;
            bArr3.getClass();
            mac.init(new SecretKeySpec(bArr3, "HmacSHA256"));
            byte[] bArrDoFinal2 = mac.doFinal(bajj.d(bArrDoFinal, bArr));
            int length = bArrDoFinal2.length;
            cqaz.a(length, 32);
            int length2 = bArrDoFinal.length;
            int i = length2 + 16;
            byte[] bArrCopyOf = Arrays.copyOf(bArrDoFinal, i + length);
            System.arraycopy(bArr, 0, bArrCopyOf, length2, 16);
            System.arraycopy(bArrDoFinal2, 0, bArrCopyOf, i, length);
            return evqs.x(bArrCopyOf);
        } catch (GeneralSecurityException e2) {
            a.o("Failed to encrypt request data", e2);
            throw e2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String A(String str, String str2, ezol ezolVar) {
        return String.format("[dcrId=%s, tachyonId=%s, browserId=%s]", str, str2, ezolVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String B(String str, ezol ezolVar) {
        return String.format("[requestId=%s, browserId=%s]", str, ezolVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void C(InputStream inputStream, OutputStream outputStream, baja bajaVar) throws GeneralSecurityException, IOException {
        if (!bajaVar.b()) {
            throw new GeneralSecurityException("Decryption key is invalid");
        }
        int i = inputStream.read();
        ekgp ekgpVar = cehf.b;
        Integer numValueOf = Integer.valueOf(i);
        if (!ekgpVar.containsKey(numValueOf)) {
            throw new GeneralSecurityException("Attachment encryption strategy not recognized.");
        }
        cehf cehfVar = (cehf) ekgpVar.get(numValueOf);
        cehfVar.getClass();
        N(cehfVar);
        int iPow = (int) Math.pow(2.0d, inputStream.read());
        bbhi.b(iPow);
        byte[] bArr = new byte[iPow];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        int i2 = 0;
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 < 0) {
                return;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
            byte[] bArrC = bbhi.c(inputStream, i2);
            cipher.init(2, new SecretKeySpec(bajaVar.d(), "AES"), new GCMParameterSpec(128, bArrCopyOf));
            cipher.updateAAD(bArrC);
            byte[] bArrDoFinal = cipher.doFinal(Arrays.copyOfRange(bArr, 12, i3));
            outputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void D(InputStream inputStream, OutputStream outputStream, baja bajaVar) throws GeneralSecurityException, IOException {
        if (!bajaVar.b()) {
            throw new GeneralSecurityException("Encryption key is invalid");
        }
        cehf cehfVar = cehf.a;
        int i = cehfVar.c;
        int i2 = 0;
        outputStream.write(0);
        N(cehfVar);
        int iPow = (int) Math.pow(2.0d, bbhi.a());
        bbhi.b(iPow);
        int i3 = iPow - 28;
        byte[] bArr = new byte[i3];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        outputStream.write((byte) bbhi.a());
        while (true) {
            int i4 = inputStream.read(bArr);
            if (i4 < 0) {
                return;
            }
            byte[] bArr2 = new byte[12];
            ejwx.a.nextBytes(bArr2);
            byte[] bArrC = bbhi.c(inputStream, i2);
            cipher.init(1, new SecretKeySpec(bajaVar.d(), "AES"), new GCMParameterSpec(128, bArr2));
            cipher.updateAAD(bArrC);
            int iMin = Math.min(i3, i4);
            byte[] bArrDoFinal = cipher.doFinal(iMin < i3 ? Arrays.copyOf(bArr, iMin) : bArr);
            outputStream.write(bArr2);
            outputStream.write(bArrDoFinal);
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void E(ConversationIdType conversationIdType) {
        cqbd cqbdVarA = a.a();
        cqbdVarA.I("Invalidating participants cache for");
        cqbdVarA.A("conversation", true != conversationIdType.b() ? conversationIdType : "all");
        cqbdVarA.r();
        if (conversationIdType.b()) {
            synchronized (this.ae) {
                cub cubVar = this.aq;
                if (cubVar != null) {
                    cubVar.f(-1);
                }
            }
            return;
        }
        synchronized (this.ae) {
            cub cubVar2 = this.aq;
            if (cubVar2 != null) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean F() {
        return ((cqey) this.Q.a()).p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean G(MessagePartCoreData messagePartCoreData) {
        cqsu cqsuVar = this.M;
        long jA = a(messagePartCoreData);
        cqss cqssVarJ = cqsuVar.j(messagePartCoreData.R(), messagePartCoreData.t(), messagePartCoreData.v());
        return cqssVarJ.b != null && jA > cqssVarJ.a.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int H(bajf bajfVar) {
        if (le.f(bajfVar.q())) {
            return 8;
        }
        if (le.j(bajfVar.q())) {
            return 6;
        }
        if (le.s(bajfVar.q())) {
            return 11;
        }
        if (le.m(bajfVar.q())) {
            return 4;
        }
        if (le.z(bajfVar.q())) {
            return 9;
        }
        if (le.y(bajfVar.q())) {
            return 10;
        }
        if (le.w(bajfVar.q())) {
            return 3;
        }
        return byed.g(bajfVar.b()) ? 12 : 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int I(bajf bajfVar) {
        if (bajfVar.d() == 1) {
            return 3;
        }
        return bajfVar.d() != 2 ? 2 : 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a(MessagePartCoreData messagePartCoreData) {
        long jA;
        long jA2;
        Uri uriV = messagePartCoreData.v();
        if (uriV != null) {
            try {
                jA = this.R.a(uriV);
            } catch (Exception e2) {
                cqbd cqbdVarE = a.e();
                cqbdVarE.I("Unable to get content length");
                cqbdVarE.A("Uri", uriV);
                cqbdVarE.s(e2);
            }
        } else {
            jA = 0;
        }
        Uri uriT = messagePartCoreData.t();
        if (uriT != null) {
            try {
                jA2 = this.R.a(uriT);
            } catch (Exception e3) {
                cqbd cqbdVarE2 = a.e();
                cqbdVarE2.I("Unable to get content length");
                cqbdVarE2.A("Uri", uriT);
                cqbdVarE2.s(e3);
            }
        } else {
            jA2 = 0;
        }
        return jA == 0 ? jA2 : jA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final bafo b(ConversationIdType conversationIdType) {
        bafo bafoVar;
        synchronized (this.ae) {
            cub cubVar = this.aq;
            bafoVar = cubVar != null ? (bafo) cubVar.c(conversationIdType) : null;
        }
        if (bafoVar != null) {
            return bafoVar;
        }
        bafo bafoVarA = this.P.a(ekgb.n(((baqm) this.ag.b()).f(conversationIdType, ((eoth) ((arsw) this.ap).a.b()).a("bugle.fix_profile_names_on_ditto"))));
        synchronized (this.ae) {
            if (this.aq == null) {
                this.aq = new cub(((Integer) bvfd.g.e()).intValue());
            }
        }
        return bafoVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju c() {
        Callable callableL = eiid.l(new Callable() { // from class: cegj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return cpge.e(this.a.h);
            }
        });
        eosc eoscVar = this.K;
        final ListenableFuture listenableFutureSubmit = eoscVar.submit(callableL);
        eiju eijuVarD = this.V.d();
        final eiju eijuVarD2 = d();
        final ListenableFuture listenableFutureJ = eika.j(eijuVarD, new ejvr() { // from class: cegk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ajnt ajntVar = (ajnt) obj;
                epcx epcxVar = (epcx) epcy.a.createBuilder();
                boolean zEquals = ajntVar.a().equals(ajnq.ENABLED);
                epcxVar.copyOnWrite();
                epcy epcyVar = (epcy) epcxVar.instance;
                boolean z = true;
                epcyVar.b |= 1;
                epcyVar.c = zEquals;
                boolean zEquals2 = ajntVar.b().equals(ajnr.SEND);
                epcxVar.copyOnWrite();
                epcy epcyVar2 = (epcy) epcxVar.instance;
                epcyVar2.b |= 2;
                epcyVar2.d = zEquals2;
                boolean zEquals3 = ajntVar.c().equals(ajns.SEND);
                epcxVar.copyOnWrite();
                epcy epcyVar3 = (epcy) epcxVar.instance;
                epcyVar3.b |= 4;
                epcyVar3.e = zEquals3;
                cqbm cqbmVar = this.a.r;
                if (!((chza) cqbmVar.a()).q() && !((chza) cqbmVar.a()).s() && !((chza) cqbmVar.a()).r()) {
                    z = false;
                }
                epcxVar.copyOnWrite();
                epcy epcyVar4 = (epcy) epcxVar.instance;
                epcyVar4.b |= 8;
                epcyVar4.f = z;
                return (epcy) epcxVar.build();
            }
        }, eoscVar);
        final eiju eijuVarH = ((aisn) this.ab.b()).a().h(new ejvr() { // from class: cegl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) throws Resources.NotFoundException {
                cehg cehgVar = this.a;
                Resources resources = cehgVar.h.getResources();
                String string = resources.getString(R.string.link_preview_enabled_pref_key);
                boolean z = resources.getBoolean(R.bool.link_preview_enabled_pref_default);
                eovt eovtVar = (eovt) eovu.a.createBuilder();
                boolean zQ = cehgVar.o.q(string, z);
                eovtVar.copyOnWrite();
                ((eovu) eovtVar.instance).c = zQ;
                eovtVar.copyOnWrite();
                ((eovu) eovtVar.instance).d = true;
                epdb epdbVar = (epdb) epdc.a.createBuilder();
                epdbVar.copyOnWrite();
                ((epdc) epdbVar.instance).b = true;
                boolean zA = ckmx.a();
                epdbVar.copyOnWrite();
                ((epdc) epdbVar.instance).c = zA;
                epdbVar.copyOnWrite();
                ((epdc) epdbVar.instance).d = true;
                epdc epdcVar = (epdc) epdbVar.build();
                eovtVar.copyOnWrite();
                eovu eovuVar = (eovu) eovtVar.instance;
                epdcVar.getClass();
                eovuVar.e = epdcVar;
                eovuVar.b |= 1;
                eovv eovvVar = (eovv) cehgVar.u.orElse(eovv.DEFAULT);
                eovtVar.copyOnWrite();
                ((eovu) eovtVar.instance).f = eovvVar.a();
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                eovtVar.copyOnWrite();
                eovu eovuVar2 = (eovu) eovtVar.instance;
                eovuVar2.b |= 4;
                eovuVar2.h = zBooleanValue;
                epdf epdfVar = (epdf) epdg.a.createBuilder();
                epdfVar.copyOnWrite();
                ((epdg) epdfVar.instance).b = true;
                evsn evsnVarBuild = epdfVar.build();
                evsnVarBuild.getClass();
                eovtVar.copyOnWrite();
                eovu eovuVar3 = (eovu) eovtVar.instance;
                eovuVar3.g = (epdg) evsnVarBuild;
                eovuVar3.b |= 2;
                return (eovu) eovtVar.build();
            }
        }, eoscVar);
        final eiju eijuVarA = ((ceus) this.n.b()).a();
        final eiju eijuVarE = eijx.e(Optional.empty());
        eijw eijwVarM = eijx.m(eijuVarA, eijuVarE);
        Callable callable = new Callable() { // from class: cegm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                cqce cqceVar = cehg.a;
                Long l = (Long) eork.q(eijuVarA);
                Optional optional = (Optional) eork.q(eijuVarE);
                eovr eovrVar = (eovr) eovs.a.createBuilder();
                long jLongValue = l != null ? l.longValue() : 0L;
                eovrVar.copyOnWrite();
                ((eovs) eovrVar.instance).c = jLongValue;
                if (optional.isPresent()) {
                    eowb eowbVar = (eowb) optional.get();
                    eovrVar.copyOnWrite();
                    eovs eovsVar = (eovs) eovrVar.instance;
                    eovsVar.d = eowbVar;
                    eovsVar.b |= 1;
                }
                return (eovs) eovrVar.build();
            }
        };
        eosc eoscVar2 = this.i;
        final eiju eijuVarA2 = eijwVarM.a(callable, eoscVar2);
        final eiju eijuVarH2 = eijx.g(new Callable() { // from class: cegn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.o.r("ditto_desktop_settings");
            }
        }, eoscVar).h(new ejvr() { // from class: cego
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    return null;
                }
                try {
                    return (eoxc) evsn.parseFrom(eoxc.a, bArr);
                } catch (evtj e2) {
                    this.a.o.n("ditto_desktop_settings");
                    cqaz.p("Failed to parse stored desktop settings", e2);
                    return null;
                }
            }
        }, eoscVar2);
        if (!((Boolean) cbpz.c.e()).booleanValue()) {
            return eijx.m(listenableFutureSubmit, eijuVarD2, listenableFutureJ, eijuVarA2, eijuVarH, eijuVarH2).a(new Callable() { // from class: cegq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    eped epedVar = (eped) epee.a.createBuilder();
                    epedVar.copyOnWrite();
                    ((epee) epedVar.instance).l = true;
                    String str = (String) eork.q(listenableFutureSubmit);
                    epedVar.copyOnWrite();
                    epee epeeVar = (epee) epedVar.instance;
                    str.getClass();
                    epeeVar.c = str;
                    epedVar.a((Iterable) eork.q(eijuVarD2));
                    epcy epcyVar = (epcy) eork.q(listenableFutureJ);
                    epedVar.copyOnWrite();
                    epee epeeVar2 = (epee) epedVar.instance;
                    epcyVar.getClass();
                    epeeVar2.f = epcyVar;
                    epeeVar2.b |= 2;
                    eovs eovsVar = (eovs) eork.q(eijuVarA2);
                    epedVar.copyOnWrite();
                    epee epeeVar3 = (epee) epedVar.instance;
                    eovsVar.getClass();
                    epeeVar3.h = eovsVar;
                    epeeVar3.b |= 16;
                    eovu eovuVar = (eovu) eork.q(eijuVarH);
                    epedVar.copyOnWrite();
                    epee epeeVar4 = (epee) epedVar.instance;
                    eovuVar.getClass();
                    epeeVar4.g = eovuVar;
                    epeeVar4.b |= 8;
                    eoxc eoxcVar = (eoxc) eork.q(eijuVarH2);
                    if (eoxcVar != null) {
                        epedVar.copyOnWrite();
                        epee epeeVar5 = (epee) epedVar.instance;
                        epeeVar5.e = eoxcVar;
                        epeeVar5.b |= 1;
                    }
                    cehg cehgVar = this.a;
                    eovq eovqVarJ = cehgVar.j();
                    epedVar.copyOnWrite();
                    epee epeeVar6 = (epee) epedVar.instance;
                    eovqVarJ.getClass();
                    epeeVar6.i = eovqVarJ;
                    epeeVar6.b |= 32;
                    if (cehgVar.I.a()) {
                        int i = cqbe.a.x;
                        epedVar.copyOnWrite();
                        ((epee) epedVar.instance).j = i;
                    }
                    return (epee) epedVar.build();
                }
            }, eoscVar2);
        }
        fcsu fcsuVar = this.ah;
        final eiju eijuVarB = ((bvkx) fcsuVar.b()).b();
        final eiju eijuVarA3 = ((bvkx) fcsuVar.b()).a();
        return eijx.m(listenableFutureSubmit, eijuVarD2, eijuVarB, eijuVarA3, listenableFutureJ, eijuVarA2, eijuVarH, eijuVarH2).a(new Callable() { // from class: ceha
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                epcy epcyVar = (epcy) eork.q(listenableFutureJ);
                evqs evqsVar = (evqs) eork.q(eijuVarB);
                String str = (String) eork.q(eijuVarA3);
                epcx epcxVar = (epcx) epcyVar.toBuilder();
                epcxVar.copyOnWrite();
                ((epcy) epcxVar.instance).g = true;
                cehg cehgVar = this.a;
                String strG = ((aika) cehgVar.C.b()).g();
                epcxVar.copyOnWrite();
                epcy epcyVar2 = (epcy) epcxVar.instance;
                strG.getClass();
                epcyVar2.j = strG;
                if (evqsVar != null) {
                    epcxVar.copyOnWrite();
                    ((epcy) epcxVar.instance).h = evqsVar;
                }
                eiju eijuVar = eijuVarH2;
                eiju eijuVar2 = eijuVarH;
                ListenableFuture listenableFuture = eijuVarA2;
                ListenableFuture listenableFuture2 = eijuVarD2;
                ListenableFuture listenableFuture3 = listenableFutureSubmit;
                epcxVar.copyOnWrite();
                epcy epcyVar3 = (epcy) epcxVar.instance;
                str.getClass();
                epcyVar3.i = str;
                eped epedVar = (eped) epee.a.createBuilder();
                epedVar.copyOnWrite();
                ((epee) epedVar.instance).l = true;
                String str2 = (String) eork.q(listenableFuture3);
                epedVar.copyOnWrite();
                epee epeeVar = (epee) epedVar.instance;
                str2.getClass();
                epeeVar.c = str2;
                epedVar.a((Iterable) eork.q(listenableFuture2));
                epcy epcyVar4 = (epcy) epcxVar.build();
                epedVar.copyOnWrite();
                epee epeeVar2 = (epee) epedVar.instance;
                epcyVar4.getClass();
                epeeVar2.f = epcyVar4;
                epeeVar2.b |= 2;
                eovs eovsVar = (eovs) eork.q(listenableFuture);
                epedVar.copyOnWrite();
                epee epeeVar3 = (epee) epedVar.instance;
                eovsVar.getClass();
                epeeVar3.h = eovsVar;
                epeeVar3.b |= 16;
                eovu eovuVar = (eovu) eork.q(eijuVar2);
                epedVar.copyOnWrite();
                epee epeeVar4 = (epee) epedVar.instance;
                eovuVar.getClass();
                epeeVar4.g = eovuVar;
                epeeVar4.b |= 8;
                eoxc eoxcVar = (eoxc) eork.q(eijuVar);
                if (eoxcVar != null) {
                    epedVar.copyOnWrite();
                    epee epeeVar5 = (epee) epedVar.instance;
                    epeeVar5.e = eoxcVar;
                    epeeVar5.b |= 1;
                }
                if (cehgVar.I.a()) {
                    int i = cqbe.a.x;
                    epedVar.copyOnWrite();
                    ((epee) epedVar.instance).j = i;
                }
                eovq eovqVarJ = cehgVar.j();
                epedVar.copyOnWrite();
                epee epeeVar6 = (epee) epedVar.instance;
                eovqVarJ.getClass();
                epeeVar6.i = eovqVarJ;
                epeeVar6.b |= 32;
                return (epee) epedVar.build();
            }
        }, eoscVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju d() {
        aofc aofcVar = this.X;
        final eiju eijuVarD = this.V.d();
        final eiju eijuVarB = aofcVar.a().b();
        return eijx.k(eijuVarD, eijuVarB).a(new Callable() { // from class: cegf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i = ekgb.d;
                final ekfw ekfwVar = new ekfw();
                final ajnt ajntVar = (ajnt) eork.q(eijuVarD);
                ekgb ekgbVar = (ekgb) eork.q(eijuVarB);
                final cehg cehgVar = this.a;
                Iterable$EL.forEach(ekgbVar, new Consumer() { // from class: cega
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        aoer aoerVar = (aoer) obj;
                        int iB = aoerVar.b();
                        String strP = aoerVar.p();
                        String strT = aoerVar.t();
                        epdp epdpVar = (epdp) epdq.a.createBuilder();
                        String strB = aoerVar.h().b();
                        epdpVar.copyOnWrite();
                        ((epdq) epdpVar.instance).b = strB;
                        ekfwVar.h(cehgVar.u(ajntVar, iB, strP, strT, (epdq) epdpVar.build()));
                        ekrw ekrwVarE = cehg.b.e();
                        ekrwVarE.X(eksq.a, "BugleNetwork");
                        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/net/NetworkUtils", "buildSubscriptionSettingsList", 2185, "NetworkUtils.java")).B("add selfId into SubSettings, selfId= %s, subId= %s", aoerVar.h(), aoerVar.b());
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                return ekfwVar.g();
            }
        }, this.K);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju e(MessagePartCoreData messagePartCoreData) {
        Uri uriK = K(messagePartCoreData);
        if (uriK == null) {
            return eijx.e(null);
        }
        int iIntValue = ((Integer) J.e()).intValue();
        final AtomicReference atomicReference = new AtomicReference();
        ehqv ehqvVarA = ehqs.a(this.h);
        ehqu ehquVarQ = L(uriK).Q(iIntValue, iIntValue);
        cegt cegtVar = new cegt(this, atomicReference);
        eiju eijuVarG = eiju.g(eooq.f(eoqt.t(rdo.b(ehquVarQ)), new rdi(cegtVar, ehqvVarA), this.K));
        ejvr ejvrVar = new ejvr() { // from class: cegu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cqce cqceVar = cehg.a;
                return (evqs) atomicReference.get();
            }
        };
        eosc eoscVar = this.i;
        return eijuVarG.h(ejvrVar, eoscVar).e(Exception.class, new ejvr() { // from class: cegv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cehg.a.s("exception getting thumbnail async", (Exception) obj);
                return null;
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju f(final bajf bajfVar, final ekgb ekgbVar) {
        final eiju eijuVarE = this.X.e(bajfVar.f());
        ajnf ajnfVar = this.V;
        final eiju eijuVarG = g(bajfVar);
        final eiju eijuVarD = ajnfVar.d();
        return eijx.m(eijuVarE, eijuVarG, eijuVarD).a(new Callable() { // from class: cegi
            /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0156  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x012b  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() {
                ParticipantsTable.BindData bindDataA;
                boolean z;
                int i;
                long micros;
                int i2;
                Optional optional;
                crtn crtnVar;
                ConversationIdType conversationIdType;
                int i3;
                ekgb ekgbVarI;
                MessageCoreData messageCoreData;
                eozo eozoVar;
                eows eowsVarA = ((cedt) eork.q(eijuVarG)).a();
                Optional optional2 = (Optional) eork.q(eijuVarE);
                ajnt ajntVar = (ajnt) eork.q(eijuVarD);
                cehg cehgVar = this.a;
                bajf bajfVar2 = bajfVar;
                bafo bafoVarB = cehgVar.b(bajfVar2.J());
                MessageIdType messageIdTypeI = bajfVar2.d.i();
                if (cehgVar.D.a()) {
                    ekrw ekrwVarH = cehg.b.h();
                    ekrwVarH.X(eksq.a, "BugleNetwork");
                    ekrd ekrdVar = (ekrd) ekrwVarH;
                    ekrdVar.X(cqnc.s, bajfVar2.J());
                    ekrdVar.X(cqnc.b, messageIdTypeI);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/net/NetworkUtils", "getConversationDetailsFromConversationDataInternal", 1172, "NetworkUtils.java")).q("Creating conversation details with latest message ID");
                }
                eowi eowiVar = (eowi) eowm.a.createBuilder();
                String strA = bajfVar2.J().a();
                eowiVar.copyOnWrite();
                eowm eowmVar = (eowm) eowiVar.instance;
                strA.getClass();
                eowmVar.c = strA;
                String strB = ejwk.b(bajfVar2.o());
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).d = strB;
                long micros2 = TimeUnit.MILLISECONDS.toMicros(bajfVar2.G());
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).f = micros2;
                String strB2 = messageIdTypeI.b();
                eowiVar.copyOnWrite();
                eowm eowmVar2 = (eowm) eowiVar.instance;
                strB2.getClass();
                eowmVar2.o = strB2;
                boolean z2 = !bajfVar2.x();
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).h = z2;
                int i4 = !bajfVar2.S() ? 1 : 0;
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).g = i4;
                eowr eowrVar = (eowr) cehg.g.getOrDefault(bajfVar2.K(), eowr.ACTIVE);
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).k = eowrVar.a();
                boolean zQ = bajfVar2.Q();
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).i = zQ;
                String str = ((SelfIdentityIdImpl) bajfVar2.f()).a;
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).j = str;
                boolean zP = bajfVar2.P();
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).m = zP;
                bafo bafoVarB2 = cehgVar.b(bajfVar2.J());
                if (!bafoVarB2.e()) {
                    if (!((aqbh) cehgVar.z.b()).a() || (bindDataA = bafoVarB2.a()) == null) {
                        int iA = bajfVar2.a();
                        z = (iA == 0 || iA == 1) ? false : true;
                    } else {
                        String strT = bindDataA.T();
                        if (TextUtils.equals(strT, "EMERGENCY+SERVICE+PROVIDER") || TextUtils.equals(strT, "EMERGENCY+SERVICE+PROVIDER+DEMO")) {
                        }
                    }
                }
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).l = z;
                int I = cehgVar.I(bajfVar2);
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).p = eowq.a(I);
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).t = eowsVarA.a();
                boolean z3 = eowsVarA == eows.RCS && bajfVar2.D();
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).u = z3;
                if (bajfVar2.R()) {
                    i = 1;
                    micros = TimeUnit.MILLISECONDS.toMicros(bajfVar2.G() + 1);
                } else {
                    i = 1;
                    micros = 0;
                }
                eowiVar.copyOnWrite();
                ((eowm) eowiVar.instance).y = micros;
                epqc epqcVar = (epqc) epqd.a.createBuilder();
                String strA2 = bajfVar2.J().a();
                epqcVar.copyOnWrite();
                epqd epqdVar = (epqd) epqcVar.instance;
                strA2.getClass();
                epqdVar.c = strA2;
                if (bajfVar2.r() != null) {
                    epqe epqeVar = (epqe) epqf.a.createBuilder();
                    String strB3 = ejwk.b(bajfVar2.r());
                    epqeVar.copyOnWrite();
                    i2 = i;
                    ((epqf) epqeVar.instance).b = strB3;
                    epqf epqfVar = (epqf) epqeVar.build();
                    epqcVar.copyOnWrite();
                    epqd epqdVar2 = (epqd) epqcVar.instance;
                    epqfVar.getClass();
                    epqdVar2.d = epqfVar;
                    epqdVar2.b |= 1;
                } else {
                    i2 = i;
                    String strM = bajfVar2.d.m();
                    if (strM != null) {
                        epqcVar.copyOnWrite();
                        ((epqd) epqcVar.instance).e = strM;
                    }
                }
                epqd epqdVar3 = (epqd) epqcVar.build();
                eowiVar.copyOnWrite();
                eowm eowmVar3 = (eowm) eowiVar.instance;
                epqdVar3.getClass();
                eowmVar3.B = epqdVar3;
                eowmVar3.b |= 32;
                if (cehgVar.G.a() || ((Boolean) cbpz.c.e()).booleanValue()) {
                    basd basdVarJ = bajfVar2.d.j();
                    epqg epqgVar = (epqg) epqh.a.createBuilder();
                    String strB4 = messageIdTypeI.b();
                    epqgVar.copyOnWrite();
                    epqh epqhVar = (epqh) epqgVar.instance;
                    strB4.getClass();
                    epqhVar.b |= 1;
                    epqhVar.c = strB4;
                    String strF = basdVarJ.f();
                    epqgVar.copyOnWrite();
                    epqh epqhVar2 = (epqh) epqgVar.instance;
                    epqhVar2.b |= 2;
                    epqhVar2.d = strF;
                    epqh epqhVar3 = (epqh) epqgVar.build();
                    eowiVar.copyOnWrite();
                    eowm eowmVar4 = (eowm) eowiVar.instance;
                    epqhVar3.getClass();
                    eowmVar4.F = epqhVar3;
                    eowmVar4.b |= 256;
                }
                if (((Boolean) cbpz.c.e()).booleanValue()) {
                    final ConversationIdType conversationIdTypeJ = bajfVar2.J();
                    eieu eieuVarK = eiiy.k("NetworkUtils#getLastReadMessageCursor");
                    try {
                        brdr brdrVarD = MessagesTable.d();
                        brdrVarD.A("NetworkUtils#getLastReadMessageCursor");
                        brdrVarD.h(new Function() { // from class: ceft
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                brec brecVar = (brec) obj;
                                cqce cqceVar = cehg.a;
                                brecVar.m(conversationIdTypeJ);
                                brecVar.O(true);
                                return brecVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        brdrVarD.y(i2);
                        bran branVar = MessagesTable.c;
                        optional = optional2;
                        brdrVarD.d(new brdo(branVar.i, false), new brdo(branVar.a, true));
                        brdrVarD.e(new Function() { // from class: cege
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                bran branVar2 = (bran) obj;
                                cqce cqceVar = cehg.a;
                                return new brao[]{branVar2.a, branVar2.C, branVar2.i};
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        brap brapVar = (brap) brdrVarD.b().p();
                        eieuVarK.close();
                        try {
                            if (brapVar.moveToFirst()) {
                                String strB5 = brapVar.q().b();
                                String strF2 = brapVar.r().f();
                                ekrw ekrwVarF = cehg.b.f();
                                ekrwVarF.X(eksq.a, "BugleNetwork");
                                ((ekrd) ((ekrd) ekrwVarF).h("com/google/android/apps/messaging/shared/net/NetworkUtils", "getLastReadMessage", 1135, "NetworkUtils.java")).D("Found last read message, messageId: %s, rcsMessageId: %s", strB5, strF2);
                                epqg epqgVar2 = (epqg) epqh.a.createBuilder();
                                epqgVar2.copyOnWrite();
                                epqh epqhVar4 = (epqh) epqgVar2.instance;
                                strB5.getClass();
                                epqhVar4.b |= 1;
                                epqhVar4.c = strB5;
                                epqgVar2.copyOnWrite();
                                epqh epqhVar5 = (epqh) epqgVar2.instance;
                                epqhVar5.b |= 2;
                                epqhVar5.d = strF2;
                                epqh epqhVar6 = (epqh) epqgVar2.build();
                                eozn eoznVar = (eozn) eozo.a.createBuilder();
                                eoznVar.copyOnWrite();
                                eozo eozoVar2 = (eozo) eoznVar.instance;
                                epqhVar6.getClass();
                                eozoVar2.c = epqhVar6;
                                eozoVar2.b |= 1;
                                long jL = brapVar.l();
                                eoznVar.copyOnWrite();
                                ((eozo) eoznVar.instance).d = jL;
                                eozoVar = (eozo) eoznVar.build();
                            } else {
                                ekrw ekrwVarF2 = cehg.b.f();
                                ekrwVarF2.X(eksq.a, "BugleNetwork");
                                ((ekrd) ((ekrd) ekrwVarF2).h("com/google/android/apps/messaging/shared/net/NetworkUtils", "getLastReadMessage", 1148, "NetworkUtils.java")).t("The whole conversation is unread, conversationId: %s", conversationIdTypeJ.a());
                                eozoVar = eozo.a;
                            }
                            brapVar.close();
                            eowiVar.copyOnWrite();
                            eowm eowmVar5 = (eowm) eowiVar.instance;
                            eozoVar.getClass();
                            eowmVar5.D = eozoVar;
                            eowmVar5.b |= 128;
                        } finally {
                        }
                    } finally {
                    }
                } else {
                    optional = optional2;
                }
                if (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue()) {
                    boolean zD = bafoVarB.d();
                    eowiVar.copyOnWrite();
                    ((eowm) eowiVar.instance).A = zD;
                }
                if (cehgVar.w.o()) {
                    boolean zN = bajfVar2.N();
                    eowiVar.copyOnWrite();
                    ((eowm) eowiVar.instance).z = zN;
                }
                final ConversationIdType conversationIdTypeJ2 = bajfVar2.J();
                String[] strArr = bodn.a;
                bodk bodkVar = new bodk(bodn.a);
                bodkVar.A("isPinnedConversation");
                bodkVar.d(new Function() { // from class: cegh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bodm bodmVar = (bodm) obj;
                        cqce cqceVar = cehg.a;
                        bodmVar.b(conversationIdTypeJ2);
                        return bodmVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                if (bodkVar.b().U()) {
                    eowiVar.copyOnWrite();
                    ((eowm) eowiVar.instance).w = true;
                }
                crtn crtnVar2 = cehgVar.t;
                ConversationIdType conversationIdTypeJ3 = bajfVar2.J();
                ArrayList<ParticipantsTable.BindData> arrayListC = bafoVarB.c();
                conversationIdTypeJ3.getClass();
                arrayListC.getClass();
                ArrayList arrayList = new ArrayList();
                if (!conversationIdTypeJ3.b() && !arrayListC.isEmpty() && !((csea) crtnVar2.b.b()).e(csof.a(conversationIdTypeJ3))) {
                    for (ParticipantsTable.BindData bindData : arrayListC) {
                        if (bindData.aa()) {
                            csdl csdlVar = csdl.a;
                            if (csdk.a(bindData.o()).b()) {
                                baxe baxeVar = (baxe) crtnVar2.a.b();
                                String strR = bindData.R();
                                eieu eieuVarK2 = eiiy.k("MessageDatabaseOperations#getLatestMessageByConversationAndSender");
                                try {
                                    ejxr ejxrVar = baxe.b;
                                    if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                                        crtnVar = crtnVar2;
                                        MessageCoreData messageCoreDataH = baxeVar.h(conversationIdTypeJ3, strR, false);
                                        eieuVarK2.close();
                                        conversationIdType = conversationIdTypeJ3;
                                        messageCoreData = messageCoreDataH;
                                    } else {
                                        crtnVar = crtnVar2;
                                        eieu eieuVarK3 = eiiy.k("MessageDatabaseOperations#getLatestMessagesByConversationAndSender");
                                        try {
                                            if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                                                ekgbVarI = baxeVar.X(conversationIdTypeJ3, strR, false);
                                                eieuVarK3.close();
                                                conversationIdType = conversationIdTypeJ3;
                                                i3 = 1;
                                            } else {
                                                String[] strArr2 = MessagesTable.a;
                                                brec brecVar = new brec();
                                                brecVar.m(conversationIdTypeJ3);
                                                brecVar.W(strR);
                                                conversationIdType = conversationIdTypeJ3;
                                                brecVar.aj(100, 117);
                                                brdv brdvVar = new brdv(brecVar);
                                                i3 = 1;
                                                ekgbVarI = baxeVar.I(brdvVar, 1);
                                                eieuVarK3.close();
                                            }
                                            ekgb ekgbVar2 = ekgbVarI;
                                            if (ekgbVar2 == null || ekgbVar2.size() != i3) {
                                                eieuVarK2.close();
                                                messageCoreData = null;
                                            } else {
                                                messageCoreData = (MessageCoreData) ekgbVar2.get(0);
                                                eieuVarK2.close();
                                            }
                                        } catch (Throwable th) {
                                            try {
                                                eieuVarK3.close();
                                                throw th;
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                                throw th;
                                            }
                                        }
                                    }
                                    if (messageCoreData != null) {
                                        arrayList.add(bindData);
                                    }
                                    conversationIdTypeJ3 = conversationIdType;
                                    crtnVar2 = crtnVar;
                                } finally {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    epef epefVar = (epef) epeg.a.createBuilder();
                    epefVar.copyOnWrite();
                    ((epeg) epefVar.instance).b = true;
                    String strR2 = ((ParticipantsTable.BindData) arrayList.get(0)).R();
                    epefVar.copyOnWrite();
                    epeg epegVar = (epeg) epefVar.instance;
                    strR2.getClass();
                    epegVar.c = strR2;
                    eowiVar.copyOnWrite();
                    eowm eowmVar6 = (eowm) eowiVar.instance;
                    epeg epegVar2 = (epeg) epefVar.build();
                    epegVar2.getClass();
                    eowmVar6.v = epegVar2;
                    eowmVar6.b |= 8;
                }
                fcsu fcsuVar = cehgVar.F;
                if (!((aqbe) fcsuVar.b()).a() && cehgVar.q.a() > 0) {
                    SelfIdentityId selfIdentityIdF = bajfVar2.f();
                    epdp epdpVar = (epdp) epdq.a.createBuilder();
                    String str2 = ((SelfIdentityIdImpl) selfIdentityIdF).a;
                    epdpVar.copyOnWrite();
                    ((epdq) epdpVar.instance).b = str2;
                    epdq epdqVar = (epdq) epdpVar.build();
                    eowiVar.copyOnWrite();
                    eowm eowmVar7 = (eowm) eowiVar.instance;
                    epdqVar.getClass();
                    eowmVar7.x = epdqVar;
                    eowmVar7.b |= 16;
                    if (optional.isEmpty()) {
                        axcy axcyVarE = ((bbdl) cehgVar.E.b()).e(selfIdentityIdF);
                        if (axcyVarE == null) {
                            ekrw ekrwVarJ = cehg.b.j();
                            ekrwVarJ.X(eksq.a, "BugleNetwork");
                            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/net/NetworkUtils", "setSubscriptionInfo", 1391, "NetworkUtils.java")).t("No subscription found for selfId: %s. Not sending subscription info from Ditto.", selfIdentityIdF);
                        } else {
                            epep epepVarT = cehgVar.t(axcyVarE.e(), (String) axcyVarE.b().map(new Function() { // from class: cegd
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    cqce cqceVar = cehg.a;
                                    return ((alqm) obj).F().a;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).orElse(null), (String) axcyVarE.b().map(new Function() { // from class: cefy
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return ((alqm) obj).l();
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).orElse(null));
                            eowiVar.copyOnWrite();
                            eowm eowmVar8 = (eowm) eowiVar.instance;
                            epepVarT.getClass();
                            eowmVar8.q = epepVarT;
                            eowmVar8.b |= 4;
                        }
                    } else {
                        epep epepVarT2 = cehgVar.t(((aoer) optional.get()).b(), ((aoer) optional.get()).p(), ((aoer) optional.get()).t());
                        eowiVar.copyOnWrite();
                        eowm eowmVar9 = (eowm) eowiVar.instance;
                        epepVarT2.getClass();
                        eowmVar9.q = epepVarT2;
                        eowmVar9.b |= 4;
                    }
                }
                if (!bajfVar2.y()) {
                    String strU = bajfVar2.u(cehgVar.h.getResources().getString(R.string.conversation_list_snippet_link));
                    epbu epbuVar = (epbu) epbx.a.createBuilder();
                    int iB = bajfVar2.b();
                    epbuVar.copyOnWrite();
                    ((epbx) epbuVar.instance).c = iB;
                    epbx epbxVar = (epbx) epbuVar.build();
                    eowj eowjVar = (eowj) eowl.a.createBuilder();
                    String strB6 = ejwk.b(strU);
                    eowjVar.copyOnWrite();
                    ((eowl) eowjVar.instance).c = strB6;
                    int iH = cehgVar.H(bajfVar2);
                    eowjVar.copyOnWrite();
                    ((eowl) eowjVar.instance).e = eowk.a(iH);
                    boolean zA = bajfVar2.A();
                    eowjVar.copyOnWrite();
                    ((eowl) eowjVar.instance).d = zA;
                    String strB7 = ejwk.b(bajfVar2.s());
                    eowjVar.copyOnWrite();
                    ((eowl) eowjVar.instance).f = strB7;
                    eowjVar.copyOnWrite();
                    eowl eowlVar = (eowl) eowjVar.instance;
                    epbxVar.getClass();
                    eowlVar.g = epbxVar;
                    eowlVar.b |= 1;
                    eowiVar.copyOnWrite();
                    eowm eowmVar10 = (eowm) eowiVar.instance;
                    eowl eowlVar2 = (eowl) eowjVar.build();
                    eowlVar2.getClass();
                    eowmVar10.e = eowlVar2;
                    eowmVar10.b |= 1;
                }
                eowiVar.a(ekgbVar);
                HashSet hashSet = new HashSet();
                Iterator<ParticipantsTable.BindData> it = bafoVarB.iterator();
                while (it.hasNext()) {
                    ParticipantsTable.BindData next = it.next();
                    if (hashSet.add(next.R()) && !bbdl.k(next)) {
                        eowiVar.c(cehgVar.s(next, true));
                    }
                }
                ConversationIdType conversationIdTypeJ4 = bajfVar2.J();
                bsbo bsboVarE = ParticipantsTable.e();
                bsboVarE.A("getInactiveConversationParticipants");
                bsbx bsbxVar = new bsbx();
                brdr brdrVarD2 = MessagesTable.d();
                brdrVarD2.f(new Function() { // from class: cehd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        cqce cqceVar = cehg.a;
                        return ((bran) obj).c;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                brec brecVar2 = new brec();
                brecVar2.m(conversationIdTypeJ4);
                brdrVarD2.g(brecVar2);
                bsbxVar.l(brdrVarD2.b());
                bsboVarE.g(bsbxVar);
                brzj brzjVar = (brzj) bsboVarE.b().p();
                try {
                    ArrayList<ParticipantsTable.BindData> arrayList2 = new ArrayList();
                    while (brzjVar.moveToNext()) {
                        ParticipantsTable.BindData bindData2 = (ParticipantsTable.BindData) brzjVar.cQ();
                        if (!hashSet.contains(bindData2.R())) {
                            arrayList2.add(bindData2);
                        }
                    }
                    brzjVar.close();
                    for (ParticipantsTable.BindData bindData3 : arrayList2) {
                        if (!bbdl.k(bindData3)) {
                            eowiVar.c(cehgVar.s(bindData3, false));
                        }
                    }
                    if (!TextUtils.isEmpty(bajfVar2.n())) {
                        Uri uri = Uri.parse(bajfVar2.n());
                        if (Objects.equals(cpbr.t(uri), "g")) {
                            cehg.J(uri, bafoVarB, eowiVar);
                        } else if (((areg) cehgVar.H.b()).a() && bajfVar2.Q()) {
                            Uri uriO = cpbr.o(uri);
                            if (uriO != null && cqmz.v(uriO)) {
                                String string = uriO.toString();
                                eowiVar.copyOnWrite();
                                eowm eowmVar11 = (eowm) eowiVar.instance;
                                string.getClass();
                                eowmVar11.E = string;
                            }
                            Uri uriN = cpbr.n(uri);
                            if (uriN != null && Objects.equals(cpbr.t(uriN), "g")) {
                                cehg.J(uriN, bafoVarB, eowiVar);
                            }
                        }
                        String strZ = cehgVar.z(uri);
                        if (strZ != null) {
                            eowiVar.copyOnWrite();
                            ((eowm) eowiVar.instance).n = strZ;
                        }
                    }
                    if (((aqbe) fcsuVar.b()).a() && cehgVar.q.a() > 0) {
                        epdq epdqVar2 = epdq.a;
                        epdp epdpVar2 = (epdp) epdqVar2.createBuilder();
                        String str3 = ((SelfIdentityIdImpl) bajfVar2.f()).a;
                        epdpVar2.copyOnWrite();
                        ((epdq) epdpVar2.instance).b = str3;
                        epdq epdqVar3 = (epdq) epdpVar2.build();
                        eowiVar.copyOnWrite();
                        eowm eowmVar12 = (eowm) eowiVar.instance;
                        epdqVar3.getClass();
                        eowmVar12.x = epdqVar3;
                        eowmVar12.b |= 16;
                        if (optional.isEmpty()) {
                            axcy axcyVarE2 = ((bbdl) cehgVar.E.b()).e(bajfVar2.f());
                            if (axcyVarE2 == null) {
                                ekrw ekrwVarJ2 = cehg.b.j();
                                ekrwVarJ2.X(eksq.a, "BugleNetwork");
                                ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/net/NetworkUtils", "setSubscriptionSettings", 2339, "NetworkUtils.java")).t("No subscription found for selfId: %s. Not sending subscription info from Ditto.", bajfVar2.f());
                            } else {
                                epew epewVarU = cehgVar.u(ajntVar, axcyVarE2.e(), (String) axcyVarE2.b().map(new Function() { // from class: cefx
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        cqce cqceVar = cehg.a;
                                        return ((alqm) obj).F().a;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).orElse(null), (String) axcyVarE2.b().map(new Function() { // from class: cefy
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        return ((alqm) obj).l();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).orElse(null), epdqVar3);
                                eowiVar.copyOnWrite();
                                eowm eowmVar13 = (eowm) eowiVar.instance;
                                epewVarU.getClass();
                                eowmVar13.C = epewVarU;
                                eowmVar13.b |= 64;
                            }
                        } else {
                            int iB2 = ((aoer) optional.get()).b();
                            String strP = ((aoer) optional.get()).p();
                            String strT2 = ((aoer) optional.get()).t();
                            epdp epdpVar3 = (epdp) epdqVar2.createBuilder();
                            String strB8 = ((aoer) optional.get()).h().b();
                            epdpVar3.copyOnWrite();
                            ((epdq) epdpVar3.instance).b = strB8;
                            epew epewVarU2 = cehgVar.u(ajntVar, iB2, strP, strT2, (epdq) epdpVar3.build());
                            eowiVar.copyOnWrite();
                            eowm eowmVar14 = (eowm) eowiVar.instance;
                            epewVarU2.getClass();
                            eowmVar14.C = epewVarU2;
                            eowmVar14.b |= 64;
                        }
                    }
                    return (eowm) eowiVar.build();
                } finally {
                }
            }
        }, this.K);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju g(final bajf bajfVar) {
        if (bajfVar.P()) {
            return eijx.e(new cedq(eows.RCS, false));
        }
        if (bajfVar.E() == 2) {
            return eijx.e(new cedq(eows.RCS, false));
        }
        if (bajfVar.E() == 1) {
            return eijx.e(new cedq(eows.XMS, false));
        }
        if (bajfVar.E() != 0) {
            return eijx.e(new cedq(eows.XMS, false));
        }
        return ((cjpo) this.ai.b()).b(bajfVar.f()).i(new eooz() { // from class: cegw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    return eijx.e(new cedq(eows.XMS, false));
                }
                cehg cehgVar = this.a;
                if (cehgVar.p.z()) {
                    return eijx.e(new cedq(eows.XMS, false));
                }
                bajf bajfVar2 = bajfVar;
                Optional optionalK = bajfVar2.k();
                if (optionalK.isEmpty()) {
                    cqbd cqbdVarE = cehg.a.e();
                    cqbdVarE.I("Other participant normalized destination should not be empty for a 1-1 conversation.");
                    cqbdVarE.A("conversation ID", bajfVar2.J());
                    cqbdVarE.r();
                    return eijx.e(new cedq(eows.XMS, false));
                }
                eiju eijuVarC = cehgVar.y.c((alqm) optionalK.get());
                ejvr ejvrVar = new ejvr() { // from class: cefw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        return Boolean.valueOf(((awhp) obj2).g());
                    }
                };
                eosc eoscVar = cehgVar.i;
                return eijuVarC.h(ejvrVar, eoscVar).h(new ejvr() { // from class: cegc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        cqce cqceVar = cehg.a;
                        return new cedq(((Boolean) obj2).booleanValue() ? eows.RCS : eows.XMS, true);
                    }
                }, eoscVar);
            }
        }, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture h(final MessagePartCoreData messagePartCoreData, cedp cedpVar, final Optional optional) {
        cqbd cqbdVarA = a.a();
        cqbdVarA.I("Uploading attachment for part with current status (before upload):");
        cqbdVarA.A("partId", messagePartCoreData.W());
        cqbdVarA.B("isBlobIdEmpty", TextUtils.isEmpty(messagePartCoreData.N()));
        cqbdVarA.B("isBlobExpired", messagePartCoreData.ba());
        cqbdVarA.z("BlobTimestamp", messagePartCoreData.d());
        cqbdVarA.B("isCompressedBlobIdEmpty", TextUtils.isEmpty(messagePartCoreData.Q()));
        cqbdVarA.B("isCompressedBlobExpired", messagePartCoreData.bb());
        cqbdVarA.z("compressedBlobTimestamp", messagePartCoreData.e());
        cqbdVarA.r();
        return cedpVar != null ? eika.k(cedpVar.l(), new eooz() { // from class: cehb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return ((cedn) this.a.k.b()).c((ezns) obj, optional, messagePartCoreData);
            }
        }, (Executor) this.aa.get()) : eooq.g(((cedm) this.j.b()).w(), new eooz() { // from class: cehc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return ((cedn) this.a.k.b()).c((ezns) obj, optional, messagePartCoreData);
            }
        }, (Executor) this.aa.get());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture i(final MessagePartCoreData messagePartCoreData, cedp cedpVar, final Optional optional) {
        return cedpVar != null ? eika.k(cedpVar.l(), new eooz() { // from class: cefu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return ((cedn) this.a.k.b()).d((ezns) obj, optional, messagePartCoreData);
            }
        }, (Executor) this.aa.get()) : eooq.g(((cedm) this.j.b()).w(), new eooz() { // from class: cefv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return ((cedn) this.a.k.b()).d((ezns) obj, optional, messagePartCoreData);
            }
        }, (Executor) this.aa.get());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eovq j() {
        eovp eovpVar = (eovp) eovq.a.createBuilder();
        eovpVar.copyOnWrite();
        ((eovq) eovpVar.instance).c = true;
        if (((Boolean) ((cczi) bvfd.o.get()).e()).booleanValue()) {
            eovpVar.copyOnWrite();
            ((eovq) eovpVar.instance).j = true;
        }
        if (bwbv.g()) {
            eovpVar.copyOnWrite();
            ((eovq) eovpVar.instance).d = true;
        }
        bvur bvurVar = this.w;
        if (bvurVar.j()) {
            eovpVar.copyOnWrite();
            ((eovq) eovpVar.instance).e = true;
        }
        if (bvurVar.o()) {
            eovpVar.copyOnWrite();
            ((eovq) eovpVar.instance).f = true;
        }
        eovpVar.copyOnWrite();
        ((eovq) eovpVar.instance).k = true;
        eovpVar.copyOnWrite();
        ((eovq) eovpVar.instance).p = true;
        eovpVar.copyOnWrite();
        ((eovq) eovpVar.instance).q = true;
        if (((Boolean) cbpz.c.e()).booleanValue()) {
            eovpVar.copyOnWrite();
            ((eovq) eovpVar.instance).r = true;
            if (((Boolean) cbpz.f.e()).booleanValue()) {
                eovpVar.copyOnWrite();
                ((eovq) eovpVar.instance).s = true;
            }
        }
        eovpVar.copyOnWrite();
        ((eovq) eovpVar.instance).n = true;
        if (((aqoz) this.an.b()).a()) {
            eovpVar.copyOnWrite();
            ((eovq) eovpVar.instance).u = true;
        }
        eovpVar.copyOnWrite();
        ((eovq) eovpVar.instance).o = true;
        eovpVar.copyOnWrite();
        ((eovq) eovpVar.instance).l = true;
        eovpVar.copyOnWrite();
        ((eovq) eovpVar.instance).m = true;
        eovpVar.copyOnWrite();
        ((eovq) eovpVar.instance).g = true;
        eovpVar.copyOnWrite();
        ((eovq) eovpVar.instance).h = true;
        eovpVar.copyOnWrite();
        ((eovq) eovpVar.instance).i = true;
        boolean zA = ((aqcd) this.ao.b()).a();
        eovpVar.copyOnWrite();
        eovq eovqVar = (eovq) eovpVar.instance;
        eovqVar.b = 1 | eovqVar.b;
        eovqVar.t = zA;
        return (eovq) eovpVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eowd k(bacr bacrVar, boolean z) {
        eowc eowcVar = (eowc) eowd.a.createBuilder();
        String string = Long.toString(bacrVar.b);
        eowcVar.copyOnWrite();
        eowd eowdVar = (eowd) eowcVar.instance;
        string.getClass();
        eowdVar.c = string;
        String strValueOf = String.valueOf(bacrVar.j);
        eowcVar.copyOnWrite();
        eowd eowdVar2 = (eowd) eowcVar.instance;
        strValueOf.getClass();
        eowdVar2.e = strValueOf;
        String str = bacrVar.f;
        if (str == null) {
            str = "";
        }
        eowcVar.copyOnWrite();
        ((eowd) eowcVar.instance).f = str;
        boolean z2 = bacrVar.m;
        eowcVar.copyOnWrite();
        ((eowd) eowcVar.instance).h = z2;
        String str2 = bacrVar.c;
        if (str2 != null) {
            eowcVar.copyOnWrite();
            ((eowd) eowcVar.instance).d = str2;
        }
        if (bacrVar.g != null) {
            if (z) {
                eowcVar.copyOnWrite();
                ((eowd) eowcVar.instance).k = true;
            } else {
                eozk eozkVarM = m(bacrVar.f());
                if (eozkVarM != null) {
                    eowcVar.copyOnWrite();
                    eowd eowdVar3 = (eowd) eowcVar.instance;
                    eowdVar3.i = eozkVarM;
                    eowdVar3.b = 1 | eowdVar3.b;
                }
            }
        }
        String strZ = z(bacrVar.f());
        if (strZ == null && z) {
            ParticipantsTable.BindData bindDataR = bbbd.r(bacrVar.b(bacrVar.c(0)));
            strZ = cexp.b(((crlw) this.T.b()).h(bindDataR.S() != null ? bindDataR.S() : bindDataR.Q()).a);
        }
        if (strZ != null) {
            eowcVar.copyOnWrite();
            ((eowd) eowcVar.instance).j = strZ;
        }
        for (int i = 0; i < bacrVar.a(); i++) {
            bacq bacqVarC = bacrVar.c(i);
            alqm alqmVar = bacqVarC.a;
            String strJ = alqmVar.j();
            String strP = alqmVar.p(((Boolean) alrj.a.e()).booleanValue());
            strJ.getClass();
            strP.getClass();
            String strB = ejwk.b(alqmVar.F().a);
            eowe eoweVar = (eowe) eowf.a.createBuilder();
            eoweVar.copyOnWrite();
            ((eowf) eoweVar.instance).c = strJ;
            eoweVar.copyOnWrite();
            ((eowf) eoweVar.instance).d = strP;
            eoweVar.copyOnWrite();
            ((eowf) eoweVar.instance).e = strB;
            int i2 = 2;
            switch (bacqVarC.b) {
                case 1:
                    i2 = 3;
                    break;
                case 2:
                    i2 = 4;
                    break;
                case 3:
                    i2 = 5;
                    break;
                case 4:
                    i2 = 6;
                    break;
                case 5:
                    i2 = 7;
                    break;
                case 6:
                    i2 = 8;
                    break;
                case 7:
                    i2 = 9;
                    break;
                case 8:
                    i2 = 10;
                    break;
                case 9:
                    i2 = 11;
                    break;
                case 10:
                    i2 = 12;
                    break;
                case 11:
                    i2 = 13;
                    break;
                case 12:
                    i2 = 14;
                    break;
                case 13:
                    i2 = 15;
                    break;
                case 14:
                    i2 = 16;
                    break;
                case 15:
                    i2 = 17;
                    break;
                case 16:
                    i2 = 18;
                    break;
                case 17:
                    i2 = 19;
                    break;
                case 18:
                    i2 = 20;
                    break;
                case 19:
                    i2 = 21;
                    break;
                case 20:
                    i2 = 22;
                    break;
            }
            eoweVar.copyOnWrite();
            ((eowf) eoweVar.instance).b = i2 - 2;
            eowcVar.copyOnWrite();
            eowd eowdVar4 = (eowd) eowcVar.instance;
            eowf eowfVar = (eowf) eoweVar.build();
            eowfVar.getClass();
            evtg evtgVar = eowdVar4.g;
            if (!evtgVar.c()) {
                eowdVar4.g = evsn.mutableCopy(evtgVar);
            }
            eowdVar4.g.add(eowfVar);
        }
        return (eowd) eowcVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eowm l(ConversationIdType conversationIdType) {
        eowi eowiVar = (eowi) eowm.a.createBuilder();
        String strA = conversationIdType.a();
        eowiVar.copyOnWrite();
        eowm eowmVar = (eowm) eowiVar.instance;
        strA.getClass();
        eowmVar.c = strA;
        eowr eowrVar = eowr.DELETED;
        eowiVar.copyOnWrite();
        ((eowm) eowiVar.instance).k = eowrVar.a();
        return (eowm) eowiVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eozk m(Uri uri) {
        cphu cphuVar = this.L;
        Context context = this.h;
        int i = this.ad;
        Bitmap bitmapB = cphuVar.b(context, uri, i, i, 0, false);
        if (bitmapB == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (!bitmapB.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
            return null;
        }
        evqs evqsVarX = evqs.x(byteArrayOutputStream.toByteArray());
        eozj eozjVar = (eozj) eozk.a.createBuilder();
        eozjVar.copyOnWrite();
        ((eozk) eozjVar.instance).e = 1;
        eozjVar.copyOnWrite();
        ((eozk) eozjVar.instance).c = "image/png";
        eozjVar.copyOnWrite();
        ((eozk) eozjVar.instance).d = evqsVarX;
        if (bitmapB.getWidth() >= 0 && bitmapB.getHeight() >= 0) {
            epdn epdnVar = (epdn) epdo.a.createBuilder();
            long width = bitmapB.getWidth();
            epdnVar.copyOnWrite();
            ((epdo) epdnVar.instance).b = width;
            long height = bitmapB.getHeight();
            epdnVar.copyOnWrite();
            ((epdo) epdnVar.instance).c = height;
            eozjVar.copyOnWrite();
            eozk eozkVar = (eozk) eozjVar.instance;
            epdo epdoVar = (epdo) epdnVar.build();
            epdoVar.getClass();
            eozkVar.f = epdoVar;
            eozkVar.b |= 1;
        }
        return (eozk) eozjVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epbl n(ConversationIdType conversationIdType, MessageIdType messageIdType) {
        epbb epbbVar = (epbb) epbl.a.createBuilder();
        String strA = conversationIdType.a();
        epbbVar.copyOnWrite();
        epbl epblVar = (epbl) epbbVar.instance;
        strA.getClass();
        epblVar.j = strA;
        String strB = messageIdType.b();
        epbbVar.copyOnWrite();
        epbl epblVar2 = (epbl) epbbVar.instance;
        strB.getClass();
        epblVar2.c = strB;
        epbu epbuVar = (epbu) epbx.a.createBuilder();
        epbuVar.copyOnWrite();
        ((epbx) epbuVar.instance).c = 300;
        epbbVar.copyOnWrite();
        epbl epblVar3 = (epbl) epbbVar.instance;
        epbx epbxVar = (epbx) epbuVar.build();
        epbxVar.getClass();
        epblVar3.g = epbxVar;
        epblVar3.b |= 4;
        return (epbl) epbbVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epbl o(baea baeaVar) {
        return r(baeaVar, false, Optional.empty());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epbl p(baea baeaVar, Optional optional) {
        return r(baeaVar, false, optional);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epbl q(baea baeaVar, boolean z) {
        return r(baeaVar, z, Optional.empty());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:116:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0a8a  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x030e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final epbl r(final baea baeaVar, boolean z, Optional optional) throws Resources.NotFoundException {
        int i;
        TextPaint textPaint;
        String string;
        String str;
        boolean z2;
        Optional optional2;
        final epbb epbbVar = (epbb) epbl.a.createBuilder();
        String strB = baeaVar.r().b();
        epbbVar.copyOnWrite();
        epbl epblVar = (epbl) epbbVar.instance;
        strB.getClass();
        epblVar.c = strB;
        String strX = baeaVar.x();
        epbbVar.copyOnWrite();
        epbl epblVar2 = (epbl) epbbVar.instance;
        strX.getClass();
        epblVar2.e = strX;
        eowz eowzVar = (eowz) eoxa.a.createBuilder();
        if (!baeaVar.Z()) {
            i = baeaVar.e() == 11 ? 5 : baeaVar.e() == 2 ? 4 : baeaVar.am() ? 3 : 2;
        }
        eowzVar.copyOnWrite();
        ((eoxa) eowzVar.instance).b = i - 2;
        epbbVar.copyOnWrite();
        epbl epblVar3 = (epbl) epbbVar.instance;
        eoxa eoxaVar = (eoxa) eowzVar.build();
        eoxaVar.getClass();
        epblVar3.f = eoxaVar;
        epblVar3.b |= 2;
        int iB = baeaVar.b() + 1;
        epbbVar.copyOnWrite();
        ((epbl) epbbVar.instance).l = iB;
        long micros = TimeUnit.MILLISECONDS.toMicros(baeaVar.h());
        epbbVar.copyOnWrite();
        ((epbl) epbbVar.instance).h = micros;
        String strA = baeaVar.q().a();
        epbbVar.copyOnWrite();
        epbl epblVar4 = (epbl) epbbVar.instance;
        strA.getClass();
        epblVar4.j = strA;
        boolean zG = byed.g(baeaVar.e());
        epbbVar.copyOnWrite();
        ((epbl) epbbVar.instance).p = zG;
        int iB2 = epcb.b(baeaVar.u().ordinal());
        epbbVar.copyOnWrite();
        ((epbl) epbbVar.instance).q = epcb.a(iB2);
        epqg epqgVar = (epqg) epqh.a.createBuilder();
        String strB2 = baeaVar.r().b();
        epqgVar.copyOnWrite();
        epqh epqhVar = (epqh) epqgVar.instance;
        strB2.getClass();
        epqhVar.b |= 1;
        epqhVar.c = strB2;
        String str2 = baeaVar.t().b;
        if (str2 != null) {
            epqgVar.copyOnWrite();
            epqh epqhVar2 = (epqh) epqgVar.instance;
            epqhVar2.b |= 2;
            epqhVar2.d = str2;
        }
        epqh epqhVar3 = (epqh) epqgVar.build();
        epbbVar.copyOnWrite();
        epbl epblVar5 = (epbl) epbbVar.instance;
        epqhVar3.getClass();
        epblVar5.w = epqhVar3;
        epblVar5.b |= 512;
        epqc epqcVar = (epqc) epqd.a.createBuilder();
        String strA2 = baeaVar.q().a();
        epqcVar.copyOnWrite();
        epqd epqdVar = (epqd) epqcVar.instance;
        strA2.getClass();
        epqdVar.c = strA2;
        if (baeaVar.y() != null) {
            epqe epqeVar = (epqe) epqf.a.createBuilder();
            String strB3 = ejwk.b(baeaVar.y());
            epqeVar.copyOnWrite();
            ((epqf) epqeVar.instance).b = strB3;
            epqf epqfVar = (epqf) epqeVar.build();
            epqcVar.copyOnWrite();
            epqd epqdVar2 = (epqd) epqcVar.instance;
            epqfVar.getClass();
            epqdVar2.d = epqfVar;
            epqdVar2.b |= 1;
        } else {
            bdxm bdxmVar = baeaVar.b;
            String strH = bdxmVar != null ? bdxmVar.h() : baeaVar.a.h();
            if (strH != null) {
                epqcVar.copyOnWrite();
                ((epqd) epqcVar.instance).e = strH;
            }
        }
        epqd epqdVar3 = (epqd) epqcVar.build();
        epbbVar.copyOnWrite();
        epbl epblVar6 = (epbl) epbbVar.instance;
        epqdVar3.getClass();
        epblVar6.v = epqdVar3;
        epblVar6.b |= 256;
        if (baeaVar.I() != null) {
            String strI = baeaVar.I();
            epbbVar.copyOnWrite();
            epbl epblVar7 = (epbl) epbbVar.instance;
            strI.getClass();
            epblVar7.d = strI;
        }
        cmvy cmvyVar = (cmvy) this.ac.b();
        Context context = this.h;
        if (cmvyVar.c(context.getResources(), baeaVar.w()) != null) {
            String strW = baeaVar.w();
            epbbVar.copyOnWrite();
            epbl epblVar8 = (epbl) epbbVar.instance;
            strW.getClass();
            epblVar8.n = strW;
        }
        if (baeaVar.ar()) {
            boolean zAr = baeaVar.ar();
            epbbVar.copyOnWrite();
            ((epbl) epbbVar.instance).o = zAr;
        }
        epbu epbuVar = (epbu) epbx.a.createBuilder();
        int iE = baeaVar.e();
        epbuVar.copyOnWrite();
        ((epbx) epbuVar.instance).c = iE;
        int iK = baeaVar.c.k();
        epbuVar.copyOnWrite();
        ((epbx) epbuVar.instance).d = iK;
        boolean zX = baeaVar.X();
        epbuVar.copyOnWrite();
        ((epbx) epbuVar.instance).g = zX;
        if (this.w.h() && baeaVar.a() == 2 && (baeaVar.e() == 19 || baeaVar.e() == 22)) {
            List listL = baeaVar.L();
            if (!listL.isEmpty()) {
                Stream map = Collection.EL.stream(listL).map(new Function() { // from class: cegr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        cqce cqceVar = cehg.a;
                        return ((badz) obj).a;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                int i2 = ekgb.d;
                ekgb ekgbVar = (ekgb) map.collect(ekcv.a);
                epbv epbvVar = (epbv) epbw.a.createBuilder();
                epbvVar.copyOnWrite();
                epbw epbwVar = (epbw) epbvVar.instance;
                evtg evtgVar = epbwVar.b;
                if (!evtgVar.c()) {
                    epbwVar.b = evsn.mutableCopy(evtgVar);
                }
                evpz.addAll(ekgbVar, epbwVar.b);
                epbw epbwVar2 = (epbw) epbvVar.build();
                epbuVar.copyOnWrite();
                epbx epbxVar = (epbx) epbuVar.instance;
                epbwVar2.getClass();
                epbxVar.h = epbwVar2;
                epbxVar.b |= 1;
            }
        }
        Optional optional3 = this.O;
        if (optional3.isEmpty()) {
            str = null;
        } else {
            if (((eoth) ((aqop) this.aj).a.b()).a("bugle.simulate_ditto_text_paint_for_message_status")) {
                textPaint = new TextPaint();
                textPaint.setTextSize(12.0f);
                textPaint.setTypeface(Typeface.SANS_SERIF);
            } else {
                textPaint = null;
            }
            Object obj = optional3.get();
            Resources resources = context.getResources();
            int iE2 = baeaVar.e();
            String string2 = "";
            if (iE2 == 24) {
                string = resources.getString(R.string.message_status_rcs_delivery_failed_recipient_not_rcs_and_no_fallback);
            } else if (iE2 == 106) {
                string = !craf.i(context) ? resources.getString(R.string.message_status_download) : null;
            } else if (iE2 != 107) {
                switch (iE2) {
                    case 4:
                    case 5:
                    case 10:
                        string = ((dalo) obj).b(baeaVar, resources);
                        break;
                    case 6:
                    case 7:
                        if ((baeaVar.ap() || baeaVar.ac()) && !((dalo) obj).c(baeaVar.b(), baeaVar.p())) {
                            string = resources.getString(R.string.message_status_trouble_sending_retrying);
                            break;
                        } else {
                            string = ((dalo) obj).b(baeaVar, resources);
                            break;
                        }
                        break;
                    case 8:
                        if (((dalo) obj).b.G()) {
                            cczv cczvVar = cgwx.a;
                            if (((Boolean) cczvVar.e()).booleanValue()) {
                                cgvx cgvxVar = !((Boolean) cczvVar.e()).booleanValue() ? null : baeaVar.t;
                                if (cgvxVar != null && cgvxVar.b == 104) {
                                    string = resources.getString(R.string.message_status_google_photos_failed_link_share);
                                    break;
                                }
                            } else if (baeaVar.b() == 1 && bvdi.d(baeaVar.a())) {
                                string = resources.getString(R.string.message_status_delete_and_try_again);
                                break;
                            } else {
                                int iB3 = baeaVar.b();
                                int i3 = R.string.message_status_trouble_sending;
                                if (iB3 == 0) {
                                    int iD = baeaVar.d();
                                    String strE = baeaVar.E();
                                    if (!TextUtils.isEmpty(strE) && iD != -1) {
                                        string = cmtx.a(strE).a(iD, resources);
                                        break;
                                    } else {
                                        string = resources.getString(R.string.message_status_trouble_sending);
                                        break;
                                    }
                                } else if (iB3 == 3) {
                                    string = resources.getString(R.string.message_status_rcs_message_failed);
                                    break;
                                } else {
                                    int iC = baeaVar.c();
                                    if (iC == 135) {
                                        i3 = R.string.mms_failure_outgoing_content;
                                        string = resources.getString(i3);
                                        break;
                                    } else if (iC == 136) {
                                        i3 = R.string.mms_failure_outgoing_unsupported;
                                        string = resources.getString(i3);
                                    } else if (iC == 193) {
                                        i3 = R.string.mms_failure_outgoing_address;
                                        string = resources.getString(i3);
                                    } else {
                                        if (iC != 229) {
                                            switch (iC) {
                                                case 130:
                                                    i3 = R.string.mms_failure_outgoing_service;
                                                    break;
                                                case 131:
                                                    i3 = R.string.mms_failure_outgoing_corrupt;
                                                    break;
                                                case 132:
                                                    break;
                                                default:
                                                    switch (iC) {
                                                        case 225:
                                                            break;
                                                        case 226:
                                                            break;
                                                        case 227:
                                                            break;
                                                        default:
                                                            switch (iC) {
                                                                case 10000:
                                                                    i3 = R.string.mms_failure_outgoing_too_large;
                                                                    break;
                                                                case 10001:
                                                                    i3 = R.string.mms_failure_attachment_failed;
                                                                    break;
                                                                case 10002:
                                                                    i3 = R.string.mms_failure_lost_rcs_v2;
                                                                    break;
                                                            }
                                                    }
                                            }
                                        }
                                        string = resources.getString(i3);
                                    }
                                }
                            }
                        }
                        break;
                    case 9:
                        string = resources.getString(R.string.message_status_send_failed_emergency_number);
                        break;
                    default:
                        switch (iE2) {
                            case 12:
                                if (!craf.i(context)) {
                                    cqaz.k(baeaVar.S());
                                    string = resources.getString(R.string.message_status_resume_sending);
                                    break;
                                }
                                break;
                            case 13:
                                if (!craf.i(context)) {
                                    if (baeaVar.ao()) {
                                        string = resources.getString(R.string.message_status_send_failed_video_too_large);
                                        break;
                                    } else if (baeaVar.an()) {
                                        string = resources.getString(R.string.message_status_send_failed_image_too_large);
                                        break;
                                    } else {
                                        string = resources.getString(R.string.message_status_send_failed_too_large);
                                        break;
                                    }
                                }
                                break;
                            case 14:
                                if (baeaVar.P()) {
                                    string = resources.getString(R.string.message_status_rcs_not_delivered_hint);
                                    break;
                                } else {
                                    string = resources.getString(R.string.message_status_sent);
                                    break;
                                }
                            default:
                                switch (iE2) {
                                    case 17:
                                    case 21:
                                        string = dalo.a(baeaVar, resources);
                                        break;
                                    case 18:
                                        string = resources.getString(R.string.message_status_send_failed_no_retry_no_fallback);
                                        break;
                                    case 19:
                                        string = ((dalo) obj).d(resources, baeaVar);
                                        break;
                                    case 20:
                                        break;
                                    case 22:
                                        string = ((dalo) obj).d(resources, baeaVar);
                                        break;
                                    default:
                                        switch (iE2) {
                                            case 111:
                                                if (!craf.i(context)) {
                                                    if (baeaVar.ao()) {
                                                        string = resources.getString(R.string.message_status_download_video_too_large);
                                                        break;
                                                    } else if (baeaVar.an()) {
                                                        string = resources.getString(R.string.message_status_download_image_too_large);
                                                        break;
                                                    } else {
                                                        string = resources.getString(R.string.message_status_download_too_large);
                                                        break;
                                                    }
                                                }
                                                break;
                                            case 112:
                                                if (!craf.i(context)) {
                                                    string = resources.getString(R.string.message_status_download_failed_sim_has_no_data);
                                                    break;
                                                }
                                                break;
                                            case 113:
                                            case 114:
                                                if (((dalo) obj).f.k()) {
                                                    string = resources.getString(R.string.fail_to_decrypt_message_metadata_info);
                                                    break;
                                                } else {
                                                    string = "";
                                                    break;
                                                }
                                        }
                                }
                        }
                }
            } else if (!craf.i(context)) {
                string = resources.getString(R.string.message_status_download_error);
            }
            if (TextUtils.isEmpty(string)) {
                bafo bafoVarB = b(baeaVar.q());
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ditto_max_status_text_size);
                Resources resources2 = context.getResources();
                int iE3 = baeaVar.e();
                if (iE3 != 1) {
                    if (iE3 != 2) {
                        z2 = false;
                        if (iE3 == 11) {
                            int size = baeaVar.h.size();
                            if (size == 0) {
                                string2 = resources2.getString(true == baeaVar.T() ? R.string.message_status_seen_media : R.string.message_status_seen_121);
                            } else {
                                int i4 = bafoVarB.d;
                                if (i4 == 1) {
                                    if (size != 1) {
                                        i4 = 1;
                                    }
                                    string2 = resources2.getString(true == baeaVar.T() ? R.string.message_status_seen_media : R.string.message_status_seen_121);
                                }
                                if (i4 == baeaVar.N().size()) {
                                    string2 = resources2.getString(true != baeaVar.T() ? R.string.message_status_media_seen_by_all : R.string.message_status_seen_by_all);
                                } else {
                                    List listN = baeaVar.N();
                                    StringBuilder sb = new StringBuilder();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < listN.size()) {
                                            String str3 = ((badz) listN.get(i5)).a;
                                            ParticipantsTable.BindData bindDataB = bafoVarB.b(str3);
                                            if (bindDataB == null) {
                                                cqbd cqbdVarE = dalo.a.e();
                                                cqbdVarE.I("Read message not loaded.");
                                                cqbdVarE.f(str3);
                                                cqbdVarE.d(baeaVar.r());
                                                cqbdVarE.r();
                                            } else {
                                                if (i5 > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(((bbcc) ((dalo) obj).h.b()).a(bindDataB, z2));
                                                i5++;
                                                z2 = false;
                                            }
                                        }
                                    }
                                    String quantityString = resources2.getQuantityString(true != baeaVar.T() ? R.plurals.message_status_media_seen_by_list : R.plurals.message_status_seen_by_list, listN.size(), sb.toString());
                                    if (textPaint != null) {
                                        cssf cssfVar = ((dalo) obj).c;
                                        resources2.getString(R.string.plus_n);
                                        string2 = cssfVar.f(quantityString, textPaint, dimensionPixelSize, R.plurals.plus_n_plural);
                                    } else {
                                        str = quantityString;
                                    }
                                }
                            }
                        } else if (iE3 != 15) {
                            if (iE3 == 101) {
                                string2 = (baeaVar.f() <= 0 || baeaVar.k() <= 0) ? resources2.getString(R.string.message_status_download) : resources2.getString(R.string.message_status_download_with_expiration_and_size, Formatter.formatShortFileSize(context, baeaVar.k()), new SimpleDateFormat("MMM d", craf.c(context)).format(new Date(baeaVar.f())));
                            } else if (iE3 == 103) {
                                string2 = resources2.getString(R.string.message_status_downloading);
                            } else if (iE3 != 115) {
                                bvdz bvdzVarU = baeaVar.u();
                                if (bvdzVarU.a()) {
                                    dalo daloVar = (dalo) obj;
                                    if (daloVar.e.b()) {
                                        boolean zBooleanValue = ((Boolean) cssx.a.e()).booleanValue();
                                        int iOrdinal = bvdzVarU.ordinal();
                                        if (iOrdinal == 1) {
                                            string2 = baeaVar.H();
                                        } else if (iOrdinal == 2) {
                                            string2 = resources2.getString(true != zBooleanValue ? R.string.vsms_message_status_text_unverified : R.string.vsms_message_status_new_text_unverified);
                                        } else if (iOrdinal == 3) {
                                            string2 = ((cqey) daloVar.d.a()).r() ? resources2.getString(true != zBooleanValue ? R.string.vsms_message_status_text_verification_in_progress : R.string.vsms_message_status_new_text_verification_in_progress) : resources2.getString(true != zBooleanValue ? R.string.vsms_message_status_text_waiting_for_connection : R.string.vsms_message_status_new_text_waiting_for_connection);
                                        }
                                    }
                                }
                                str = null;
                            }
                        }
                    } else {
                        string2 = resources2.getString(R.string.message_status_delivered);
                    }
                    str = string2;
                } else {
                    z2 = false;
                }
                if (!baeaVar.ah() && baui.o(baeaVar.e()) && bvdn.CFS_AUTO_FALLBACK_ON_OUTGOING_FAILURE.equals(baeaVar.c.L())) {
                    string2 = baeaVar.ap() ? resources2.getString(R.string.message_status_sms_auto_fallback_sent) : resources2.getString(R.string.message_status_mms_auto_fallback_sent);
                } else if (baeaVar.ap()) {
                    string2 = bafoVarB.d > 1 ? resources2.getString(R.string.broadcast_sms_text) : resources2.getString(R.string.sms_text);
                } else if (baeaVar.ac()) {
                    string2 = resources2.getString(R.string.mms_text);
                } else if (baeaVar.ah()) {
                    ParticipantsTable.BindData bindDataA = bafoVarB.a();
                    if (bindDataA == null || bvdi.b(baeaVar.a()) || !baeaVar.ah() || bindDataA.p() == 1) {
                        bdxm bdxmVar2 = baeaVar.b;
                        if (bdxmVar2 != null) {
                            bdxmVar2.aA(150, "recipient_offline_timestamp_ms");
                            optional2 = bdxmVar2.cb;
                        } else {
                            bfsb bfsbVar = baeaVar.a;
                            bfsbVar.aA(148, "recipient_offline_timestamp_ms");
                            optional2 = bfsbVar.bY;
                        }
                        string2 = (baeaVar.ah() && baui.o(baeaVar.e()) && optional2.isPresent() && Instant.ofEpochMilli(baeaVar.i()).isAfter((Instant) optional2.get())) ? resources2.getString(R.string.message_status_rcs_not_delivered_recipient_may_be_offline) : baeaVar.P() ? resources2.getString(R.string.message_status_rcs_not_delivered_hint) : resources2.getString(R.string.message_status_sent);
                    } else {
                        boolean z3 = (((Boolean) cixl.a.e()).booleanValue() && baeaVar.e() == 17) ? true : z2;
                        if (baui.o(baeaVar.e())) {
                            dalo daloVar2 = (dalo) obj;
                            final awij awijVar = daloVar2.i;
                            Optional map2 = ((alrj) daloVar2.g.b()).q(bindDataA).e().map(new Function() { // from class: awig
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    return awijVar.b((aubq) obj2);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).filter(new Predicate() { // from class: awih
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                /* renamed from: negate */
                                public final /* synthetic */ Predicate mo538negate() {
                                    return Predicate$CC.$default$negate(this);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj2) {
                                    return !Instant.EPOCH.equals(((asts) obj2).b());
                                }
                            }).map(new Function() { // from class: awii
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    return assi.b(((asts) obj2).a());
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            if (!map2.isPresent() || ((assi) map2.get()).h()) {
                            }
                            string2 = dalo.a(baeaVar, resources2);
                        } else if (z3) {
                            string2 = dalo.a(baeaVar, resources2);
                        }
                    }
                } else {
                    cqbd cqbdVarB = dalo.a.b();
                    cqbdVarB.I("MessageStatusHelper#getOutgoingCompleteOrRevocationPendingString on impossible message type:");
                    cqbdVarB.G(baeaVar.b());
                    cqbdVarB.r();
                }
                str = string2;
            } else {
                str = string;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            if (MessageData.cL(baeaVar.e())) {
                epbuVar.copyOnWrite();
                epbx epbxVar2 = (epbx) epbuVar.instance;
                str.getClass();
                epbxVar2.e = str;
            } else {
                epbuVar.copyOnWrite();
                epbx epbxVar3 = (epbx) epbuVar.instance;
                str.getClass();
                epbxVar3.f = str;
            }
        }
        epbbVar.copyOnWrite();
        epbl epblVar9 = (epbl) epbbVar.instance;
        epbx epbxVar4 = (epbx) epbuVar.build();
        epbxVar4.getClass();
        epblVar9.g = epbxVar4;
        epblVar9.b |= 4;
        if (byed.g(baeaVar.e())) {
            String strG = baeaVar.G(context);
            if (!TextUtils.isEmpty(strG)) {
                epbf epbfVar = (epbf) epbi.a.createBuilder();
                epcp epcpVar = (epcp) epcq.a.createBuilder();
                epcpVar.copyOnWrite();
                epcq epcqVar = (epcq) epcpVar.instance;
                strG.getClass();
                epcqVar.b = strG;
                epbfVar.copyOnWrite();
                epbi epbiVar = (epbi) epbfVar.instance;
                epcq epcqVar2 = (epcq) epcpVar.build();
                epcqVar2.getClass();
                epbiVar.c = epcqVar2;
                epbiVar.b = 2;
                epbbVar.a(epbfVar);
            }
            epbj epbjVar = (epbj) epbk.a.createBuilder();
            Stream map3 = Collection.EL.stream(baeaVar.i).map(new Function() { // from class: cegb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    cqce cqceVar = cehg.a;
                    return ((bajt) obj2).a;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            int i6 = ekgb.d;
            Iterable iterable = (Iterable) map3.collect(ekcv.a);
            epbjVar.copyOnWrite();
            epbk epbkVar = (epbk) epbjVar.instance;
            evtg evtgVar2 = epbkVar.b;
            if (!evtgVar2.c()) {
                epbkVar.b = evsn.mutableCopy(evtgVar2);
            }
            evpz.addAll(iterable, epbkVar.b);
            if (byed.a.contains(Integer.valueOf(baeaVar.e()))) {
                String strX2 = baeaVar.x();
                epbjVar.copyOnWrite();
                epbk epbkVar2 = (epbk) epbjVar.instance;
                strX2.getClass();
                epbkVar2.c = strX2;
            }
            epbk epbkVar3 = (epbk) epbjVar.build();
            epbbVar.copyOnWrite();
            epbl epblVar10 = (epbl) epbbVar.instance;
            epbkVar3.getClass();
            epblVar10.u = epbkVar3;
            epblVar10.b |= 128;
        } else {
            List<MessagePartCoreData> list = baeaVar.g;
            if (list != null) {
                for (MessagePartCoreData messagePartCoreData : list) {
                    if (messagePartCoreData != null && messagePartCoreData.W() != null) {
                        epbf epbfVar2 = (epbf) epbi.a.createBuilder();
                        String strW2 = messagePartCoreData.W();
                        epbfVar2.copyOnWrite();
                        epbi epbiVar2 = (epbi) epbfVar2.instance;
                        strW2.getClass();
                        epbiVar2.d = strW2;
                        String strR = messagePartCoreData.R();
                        epbd epbdVar = (epbd) cedu.a.get(strR != null ? strR.toLowerCase(Locale.US) : null);
                        if (messagePartCoreData.bv()) {
                            String strAb = messagePartCoreData.ab();
                            if (!TextUtils.isEmpty(strAb)) {
                                epcp epcpVar2 = (epcp) epcq.a.createBuilder();
                                epcpVar2.copyOnWrite();
                                epcq epcqVar3 = (epcq) epcpVar2.instance;
                                strAb.getClass();
                                epcqVar3.b = strAb;
                                epbfVar2.copyOnWrite();
                                epbi epbiVar3 = (epbi) epbfVar2.instance;
                                epcq epcqVar4 = (epcq) epcpVar2.build();
                                epcqVar4.getClass();
                                epbiVar3.c = epcqVar4;
                                epbiVar3.b = 2;
                            }
                        } else if (messagePartCoreData.bo()) {
                            epbe epbeVarM = M(baeaVar, messagePartCoreData, epbd.IMAGE_JPEG);
                            epbg epbgVar = (epbg) epbh.a.createBuilder();
                            epbgVar.copyOnWrite();
                            epbh epbhVar = (epbh) epbgVar.instance;
                            epbeVarM.getClass();
                            epbhVar.c = epbeVarM;
                            epbhVar.b |= 1;
                            String strAb2 = messagePartCoreData.ab();
                            if (!TextUtils.isEmpty(strAb2)) {
                                epcp epcpVar3 = (epcp) epcq.a.createBuilder();
                                epcpVar3.copyOnWrite();
                                epcq epcqVar5 = (epcq) epcpVar3.instance;
                                strAb2.getClass();
                                epcqVar5.b = strAb2;
                                epcq epcqVar6 = (epcq) epcpVar3.build();
                                epbgVar.copyOnWrite();
                                epbh epbhVar2 = (epbh) epbgVar.instance;
                                epcqVar6.getClass();
                                epbhVar2.d = epcqVar6;
                                epbhVar2.b |= 2;
                            }
                            epbfVar2.copyOnWrite();
                            epbi epbiVar4 = (epbi) epbfVar2.instance;
                            epbh epbhVar3 = (epbh) epbgVar.build();
                            epbhVar3.getClass();
                            epbiVar4.c = epbhVar3;
                            epbiVar4.b = 5;
                        } else {
                            if (epbdVar == null) {
                                cqbd cqbdVarC = a.c();
                                cqbdVarC.I("Unrecognized content");
                                cqbdVarC.A(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, strR);
                                cqbdVarC.r();
                                if (TextUtils.isEmpty(strR)) {
                                    epbdVar = epbd.UNSPECIFIED_TYPE;
                                } else if (strR.startsWith("image/")) {
                                    epbdVar = epbd.IMAGE_UNSPECIFIED;
                                } else if (strR.startsWith("video/")) {
                                    epbdVar = epbd.VIDEO_UNSPECIFIED;
                                } else if (strR.startsWith("audio/")) {
                                    epbdVar = epbd.AUDIO_UNSPECIFIED;
                                } else if (strR.startsWith("application/")) {
                                    epbdVar = epbd.APP_UNSPECIFIED;
                                }
                            }
                            epbe epbeVarM2 = M(baeaVar, messagePartCoreData, epbdVar);
                            epbfVar2.copyOnWrite();
                            epbi epbiVar5 = (epbi) epbfVar2.instance;
                            epbeVarM2.getClass();
                            epbiVar5.c = epbeVarM2;
                            epbiVar5.b = 3;
                        }
                        epbbVar.a(epbfVar2);
                    }
                }
            }
        }
        String str4 = baeaVar.u;
        if (str4 != null) {
            epbf epbfVar3 = (epbf) epbi.a.createBuilder();
            String strValueOf = String.valueOf(baeaVar.r().b());
            epbfVar3.copyOnWrite();
            ((epbi) epbfVar3.instance).d = strValueOf.concat("caption");
            epcp epcpVar4 = (epcp) epcq.a.createBuilder();
            epcpVar4.copyOnWrite();
            ((epcq) epcpVar4.instance).b = str4;
            epbfVar3.copyOnWrite();
            epbi epbiVar6 = (epbi) epbfVar3.instance;
            epcq epcqVar7 = (epcq) epcpVar4.build();
            epcqVar7.getClass();
            epbiVar6.c = epcqVar7;
            epbiVar6.b = 2;
            epbi epbiVar7 = (epbi) epbfVar3.build();
            epbbVar.copyOnWrite();
            epbl epblVar11 = (epbl) epbbVar.instance;
            epbiVar7.getClass();
            epblVar11.a();
            epblVar11.k.add(epbiVar7);
        }
        if (this.Y.c() && baeaVar.n.isPresent() && !((bpvd) baeaVar.n.get()).y() && !((bpvd) baeaVar.n.get()).x()) {
            Object obj2 = baeaVar.n.get();
            epbo epboVar = (epbo) epbp.a.createBuilder();
            bpvd bpvdVar = (bpvd) obj2;
            long micros2 = TimeUnit.MILLISECONDS.toMicros(bpvdVar.k());
            epboVar.copyOnWrite();
            ((epbp) epboVar.instance).c = micros2;
            if (!TextUtils.isEmpty(bpvdVar.s())) {
                String strS = bpvdVar.s();
                epboVar.copyOnWrite();
                epbp epbpVar = (epbp) epboVar.instance;
                strS.getClass();
                epbpVar.b = strS;
            }
            if (!TextUtils.isEmpty(bpvdVar.r())) {
                String strR2 = bpvdVar.r();
                epboVar.copyOnWrite();
                epbp epbpVar2 = (epbp) epboVar.instance;
                strR2.getClass();
                epbpVar2.d = strR2;
            }
            if (!TextUtils.isEmpty(bpvdVar.o())) {
                String strO = bpvdVar.o();
                epboVar.copyOnWrite();
                epbp epbpVar3 = (epbp) epboVar.instance;
                strO.getClass();
                epbpVar3.e = strO;
            }
            if (!TextUtils.isEmpty(bpvdVar.q())) {
                String strQ = bpvdVar.q();
                epboVar.copyOnWrite();
                epbp epbpVar4 = (epbp) epboVar.instance;
                strQ.getClass();
                epbpVar4.f = strQ;
            }
            if (!TextUtils.isEmpty(bpvdVar.p())) {
                String strP = bpvdVar.p();
                epboVar.copyOnWrite();
                epbp epbpVar5 = (epbp) epboVar.instance;
                strP.getClass();
                epbpVar5.g = strP;
            }
            epbp epbpVar6 = (epbp) epboVar.build();
            epbbVar.copyOnWrite();
            epbl epblVar12 = (epbl) epbbVar.instance;
            epbpVar6.getClass();
            epblVar12.m = epbpVar6;
            epblVar12.b |= 16;
        }
        cklv cklvVar = baeaVar.r;
        if (cklvVar != null) {
            int i7 = ekgb.d;
            ekfw ekfwVar = new ekfw();
            for (ckme ckmeVar : cklvVar.b) {
                epcz epczVar = (epcz) epda.a.createBuilder();
                ckmb ckmbVar = ckmeVar.c;
                if (ckmbVar == null) {
                    ckmbVar = ckmb.a;
                }
                epczVar.copyOnWrite();
                epda epdaVar = (epda) epczVar.instance;
                ckmbVar.getClass();
                epdaVar.c = ckmbVar;
                epdaVar.b |= 1;
                Iterator<E> it = ckmeVar.d.iterator();
                while (it.hasNext()) {
                    ckly cklyVar = ((ckmi) it.next()).c;
                    if (cklyVar == null) {
                        cklyVar = ckly.a;
                    }
                    String str5 = cklyVar.b;
                    epczVar.copyOnWrite();
                    epda epdaVar2 = (epda) epczVar.instance;
                    str5.getClass();
                    evtg evtgVar3 = epdaVar2.d;
                    if (!evtgVar3.c()) {
                        epdaVar2.d = evsn.mutableCopy(evtgVar3);
                    }
                    epdaVar2.d.add(str5);
                }
                ekfwVar.h((epda) epczVar.build());
            }
            ekgb ekgbVarG = ekfwVar.g();
            epbbVar.copyOnWrite();
            epbl epblVar13 = (epbl) epbbVar.instance;
            evtg evtgVar4 = epblVar13.r;
            if (!evtgVar4.c()) {
                epblVar13.r = evsn.mutableCopy(evtgVar4);
            }
            evpz.addAll(ekgbVarG, epblVar13.r);
        }
        if (z) {
            epbbVar.copyOnWrite();
            ((epbl) epbbVar.instance).s = true;
        }
        this.Z.ifPresent(new Consumer() { // from class: cegs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj3) {
                cqce cqceVar = cehg.a;
                ((ahqr) ((fcsu) obj3).b()).a(epbbVar, baeaVar);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        if (this.am.a()) {
            if (optional.isPresent()) {
                epcj epcjVar = (epcj) optional.get();
                epbbVar.copyOnWrite();
                epbl epblVar14 = (epbl) epbbVar.instance;
                epblVar14.x = epcjVar;
                epblVar14.b |= 1024;
            } else {
                ParticipantsTable.BindData bindDataB2 = b(baeaVar.q()).b(baeaVar.x());
                if (bindDataB2 != null) {
                    epcj epcjVarS = s(bindDataB2, true);
                    epbbVar.copyOnWrite();
                    epbl epblVar15 = (epbl) epbbVar.instance;
                    epcjVarS.getClass();
                    epblVar15.x = epcjVarS;
                    epblVar15.b |= 1024;
                }
            }
        }
        return (epbl) epbbVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epcj s(ParticipantsTable.BindData bindData, boolean z) {
        ejwl.b(!bbdl.k(bindData), "Use getParticipantProtoFromSelfIdentity() for building self-identities");
        epck epckVar = (epck) epcm.a.createBuilder();
        String strR = bindData.R();
        epckVar.copyOnWrite();
        epcm epcmVar = (epcm) epckVar.instance;
        strR.getClass();
        epcmVar.d = strR;
        String strT = bindData.T();
        if (!TextUtils.isEmpty(strT)) {
            int i = true != bbbe.c(bindData) ? 3 : 4;
            epckVar.copyOnWrite();
            ((epcm) epckVar.instance).b = epcl.a(i);
            epckVar.copyOnWrite();
            epcm epcmVar2 = (epcm) epckVar.instance;
            strT.getClass();
            epcmVar2.c = strT;
        }
        int iE = ((crlw) this.T.b()).e(cpbs.a(bindData.T()), false);
        epci epciVar = (epci) epcj.a.createBuilder();
        epciVar.copyOnWrite();
        epcj epcjVar = (epcj) epciVar.instance;
        epcm epcmVar3 = (epcm) epckVar.build();
        epcmVar3.getClass();
        epcjVar.c = epcmVar3;
        epcjVar.b |= 1;
        epciVar.copyOnWrite();
        ((epcj) epciVar.instance).g = false;
        String strB = cexp.b(iE);
        epciVar.copyOnWrite();
        epcj epcjVar2 = (epcj) epciVar.instance;
        strB.getClass();
        epcjVar2.f = strB;
        epes epesVarA = cexp.a(bindData.r());
        epciVar.copyOnWrite();
        epcj epcjVar3 = (epcj) epciVar.instance;
        epesVarA.getClass();
        epcjVar3.h = epesVarA;
        epcjVar3.b |= 4;
        int iB = epcb.b(bindData.D().ordinal());
        epciVar.copyOnWrite();
        ((epcj) epciVar.instance).n = epcb.a(iB);
        if (!TextUtils.isEmpty(bindData.O())) {
            String strO = bindData.O();
            epciVar.copyOnWrite();
            epcj epcjVar4 = (epcj) epciVar.instance;
            strO.getClass();
            epcjVar4.o = strO;
        }
        ProfilesTable.BindData bindData2 = !bindData.aF("profiles_table_join_tag") ? null : (ProfilesTable.BindData) bindData.ax("profiles_table_join_tag", ProfilesTable.BindData.class);
        if (bindData2 != null) {
            epcv epcvVar = (epcv) epcw.a.createBuilder();
            if (!TextUtils.isEmpty(bindData2.v())) {
                String strV = bindData2.v();
                epcvVar.copyOnWrite();
                epcw epcwVar = (epcw) epcvVar.instance;
                strV.getClass();
                epcwVar.b = strV;
            }
            if (!TextUtils.isEmpty(bindData2.w())) {
                String strW = bindData2.w();
                epcvVar.copyOnWrite();
                epcw epcwVar2 = (epcw) epcvVar.instance;
                strW.getClass();
                epcwVar2.c = strW;
            }
            if (!TextUtils.isEmpty(bindData2.x())) {
                String strX = bindData2.x();
                epcvVar.copyOnWrite();
                epcw epcwVar3 = (epcw) epcvVar.instance;
                strX.getClass();
                epcwVar3.d = strX;
            }
            epciVar.copyOnWrite();
            epcj epcjVar5 = (epcj) epciVar.instance;
            epcw epcwVar4 = (epcw) epcvVar.build();
            epcwVar4.getClass();
            epcjVar5.s = epcwVar4;
            epcjVar5.b |= 8;
        }
        Uri uriX = bindData.x();
        if (!TextUtils.isEmpty(bindData.S())) {
            String strS = bindData.S();
            epciVar.copyOnWrite();
            epcj epcjVar6 = (epcj) epciVar.instance;
            strS.getClass();
            epcjVar6.j = strS;
        }
        if (uriX != null) {
            epciVar.copyOnWrite();
            ((epcj) epciVar.instance).k = true;
        }
        if (!TextUtils.isEmpty(bindData.P())) {
            String strP = bindData.P();
            epciVar.copyOnWrite();
            epcj epcjVar7 = (epcj) epciVar.instance;
            strP.getClass();
            epcjVar7.d = strP;
        }
        if (!TextUtils.isEmpty(bindData.Q())) {
            String strQ = bindData.Q();
            epciVar.copyOnWrite();
            epcj epcjVar8 = (epcj) epciVar.instance;
            strQ.getClass();
            epcjVar8.e = strQ;
        }
        boolean zAa = bindData.aa();
        epciVar.copyOnWrite();
        ((epcj) epciVar.instance).l = zAa;
        int iO = bindData.o();
        epciVar.copyOnWrite();
        ((epcj) epciVar.instance).m = iO;
        boolean zX = bindData.X();
        epciVar.copyOnWrite();
        ((epcj) epciVar.instance).p = zX;
        epciVar.copyOnWrite();
        ((epcj) epciVar.instance).i = z;
        return (epcj) epciVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epep t(int i, String str, String str2) {
        crny crnyVar = this.q;
        crof crofVarH = crnyVar.h(i);
        epeo epeoVar = (epeo) epep.a.createBuilder();
        epes epesVarA = cexp.a(i);
        epeoVar.copyOnWrite();
        epep epepVar = (epep) epeoVar.instance;
        epesVarA.getClass();
        epepVar.c = epesVarA;
        epepVar.b |= 1;
        int iC = crnyVar.c();
        epeoVar.copyOnWrite();
        ((epep) epeoVar.instance).d = i == iC;
        String strB = cexp.b(crofVarH.b());
        epeoVar.copyOnWrite();
        epep epepVar2 = (epep) epeoVar.instance;
        strB.getClass();
        epepVar2.f = strB;
        int iD = crofVarH.d();
        epeoVar.copyOnWrite();
        ((epep) epeoVar.instance).g = iD;
        if (crofVarH.r() != null) {
            String strR = crofVarH.r();
            epeoVar.copyOnWrite();
            epep epepVar3 = (epep) epeoVar.instance;
            strR.getClass();
            epepVar3.e = strR;
        }
        epeo epeoVar2 = (epeo) ((epep) epeoVar.build()).toBuilder();
        if (str != null) {
            epeoVar2.copyOnWrite();
            epep epepVar4 = (epep) epeoVar2.instance;
            epepVar4.b |= 2;
            epepVar4.h = str;
        }
        if (str2 != null) {
            epeoVar2.copyOnWrite();
            epep epepVar5 = (epep) epeoVar2.instance;
            epepVar5.b |= 4;
            epepVar5.i = str2;
        }
        return (epep) epeoVar2.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final epew u(ajnt ajntVar, int i, String str, String str2, epdq epdqVar) {
        eieu eieuVarK = eiiy.k("NetworkUtils#createSubscriptionSettings_dsdrGroupsFlag");
        try {
            epep epepVarT = t(i, str, str2);
            eieuVarK.close();
            epet epetVar = (epet) epew.a.createBuilder();
            epetVar.copyOnWrite();
            epew epewVar = (epew) epetVar.instance;
            epepVarT.getClass();
            epewVar.c = epepVarT;
            epewVar.b |= 1;
            if (((dggw) this.S.b()).w(i)) {
                epeu epeuVar = (epeu) epev.a.createBuilder();
                boolean zEquals = ajntVar.a().equals(ajnq.ENABLED);
                epeuVar.copyOnWrite();
                ((epev) epeuVar.instance).b = zEquals;
                epev epevVar = (epev) epeuVar.build();
                epetVar.copyOnWrite();
                epew epewVar2 = (epew) epetVar.instance;
                epevVar.getClass();
                epewVar2.d = epevVar;
                epewVar2.b |= 2;
                if (((Boolean) cbpz.c.e()).booleanValue() && ((Boolean) cbpz.d.e()).booleanValue() && !epepVarT.i.isEmpty()) {
                    try {
                        Optional optionalJ = ((dggz) this.al.b()).j(((dggl) this.ak.b()).a(epepVarT.i));
                        if (optionalJ.isPresent()) {
                            String str3 = ((dgiq) optionalJ.get()).o().mFtHttpContentServerUri;
                            String str4 = (String) ((dgiq) optionalJ.get()).v().orElse("");
                            epetVar.copyOnWrite();
                            epew epewVar3 = (epew) epetVar.instance;
                            str3.getClass();
                            epewVar3.g = str3;
                            epetVar.copyOnWrite();
                            epew epewVar4 = (epew) epetVar.instance;
                            str4.getClass();
                            epewVar4.h = str4;
                        }
                    } catch (IllegalArgumentException e2) {
                        ekrw ekrwVarJ = b.j();
                        ekrwVarJ.X(eksq.a, "BugleNetwork");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e2)).h("com/google/android/apps/messaging/shared/net/NetworkUtils", "createSubscriptionSettings", (char) 2805, "NetworkUtils.java")).q("Fail to get copper url and tachyon url");
                    }
                }
            }
            boolean z = !this.W.d(i);
            epetVar.copyOnWrite();
            ((epew) epetVar.instance).e = z;
            epetVar.copyOnWrite();
            epew epewVar5 = (epew) epetVar.instance;
            epdqVar.getClass();
            epewVar5.f = epdqVar;
            epewVar5.b |= 4;
            return (epew) epetVar.build();
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final evqs v(evqs evqsVar, ezol ezolVar) {
        if (evqsVar != null && !evqsVar.H()) {
            bajj bajjVarA = bajj.a(ezolVar.c);
            if (bajjVarA == null && (bajjVarA = this.U.d(ezolVar)) != null) {
                bajj.b(ezolVar.c, bajjVarA);
            }
            if (bajjVarA != null && bajjVarA.c()) {
                return x(evqsVar, bajjVarA);
            }
            a.p("No Ditto encryption key in database");
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final evqs w(MessagePartCoreData messagePartCoreData) {
        Uri uriK = K(messagePartCoreData);
        evqs evqsVarX = null;
        if (uriK == null) {
            return null;
        }
        int iIntValue = ((Integer) J.e()).intValue();
        rtd rtdVarT = L(uriK).t(iIntValue, iIntValue);
        try {
            try {
                Bitmap bitmap = (Bitmap) dqle.a(rtdVarT);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (bitmap.compress(this.x, ((Integer) c.e()).intValue(), byteArrayOutputStream)) {
                    evqsVarX = evqs.x(byteArrayOutputStream.toByteArray());
                }
            } finally {
                ehqs.a(this.h).l(rtdVarT);
            }
        } catch (InterruptedException | ExecutionException e2) {
            a.s("exception getting thumbnail", e2);
        }
        return evqsVarX;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional y(evqs evqsVar, String str, ezol ezolVar) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArr;
        byte[] bArr2;
        if (evqsVar == null || evqsVar.H()) {
            return Optional.of(evqs.b);
        }
        bajj bajjVarA = bajj.a(ezolVar.c);
        if (bajjVarA == null && (bajjVarA = this.U.d(ezolVar)) != null) {
            bajj.b(ezolVar.c, bajjVarA);
        }
        if (bajjVarA == null || !bajjVarA.c()) {
            cqbd cqbdVarC = a.c();
            cqbdVarC.I("No Ditto encryption key in database");
            cqbdVarC.A("request ID", B(str, ezolVar));
            cqbdVarC.r();
            return Optional.empty();
        }
        int iD = evqsVar.d() - 48;
        byte[] bArr3 = null;
        if (iD <= 0) {
            bArr = null;
        } else {
            bArr = new byte[iD];
            evqsVar.G(bArr, 0, 0, iD);
        }
        int iD2 = evqsVar.d() - 48;
        if (iD2 <= 0) {
            bArr2 = null;
        } else {
            bArr2 = new byte[16];
            evqsVar.G(bArr2, iD2, 0, 16);
        }
        int iD3 = evqsVar.d();
        if (iD3 - 48 > 0) {
            byte[] bArr4 = new byte[32];
            evqsVar.G(bArr4, iD3 - 32, 0, 32);
            bArr3 = bArr4;
        }
        if (bArr == null || bArr2 == null || bArr3 == null) {
            cqbd cqbdVarE = a.e();
            cqbdVarE.I("Unable to parse cipher text");
            cqbdVarE.A("request ID", B(str, ezolVar));
            cqbdVarE.r();
            return Optional.empty();
        }
        byte[] bArrD = bajj.d(bArr, bArr2);
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            byte[] bArr5 = bajjVarA.e;
            bArr5.getClass();
            mac.init(new SecretKeySpec(bArr5, "HmacSHA256"));
            if (MessageDigest.isEqual(mac.doFinal(bArrD), bArr3)) {
                Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
                byte[] bArr6 = bajjVarA.d;
                bArr6.getClass();
                cipher.init(2, new SecretKeySpec(bArr6, "AES"), new IvParameterSpec(bArr2));
                return Optional.of(evqs.x(cipher.doFinal(bArr)));
            }
            cqbd cqbdVarE2 = a.e();
            cqbdVarE2.I("Mismatched signature");
            cqbdVarE2.A("request ID", B(str, ezolVar));
            cqbdVarE2.r();
            return Optional.empty();
        } catch (GeneralSecurityException e2) {
            cqbd cqbdVarE3 = a.e();
            cqbdVarE3.I("Failed to decrypt request data");
            cqbdVarE3.A("request ID", B(str, ezolVar));
            cqbdVarE3.s(e2);
            return Optional.empty();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String z(Uri uri) {
        String strU = cpbr.u(uri);
        if (strU == null) {
            return null;
        }
        return cexp.b(((crlw) this.T.b()).h(strU).a);
    }
}
