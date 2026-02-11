package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.car.app.hardware.info.EnergyProfile;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.ims.rcsservice.chatsession.message.ChatMessage;
import com.google.communication.synapse.security.scytale.DecryptResult;
import com.google.communication.synapse.security.scytale.DecryptState;
import com.google.communication.synapse.security.scytale.EncryptResult;
import com.google.communication.synapse.security.scytale.NativeMessageEncryptorV2;
import com.google.communication.synapse.security.scytale.PlaintextMessage;
import com.google.communication.synapse.security.scytale.ReceiptError;
import com.google.communication.synapse.security.scytale.ReceiptInfo;
import com.google.communication.synapse.security.scytale.Scope;
import com.google.communication.synapse.security.scytale.SecureMessage;
import com.google.communication.synapse.security.scytale.SecureMessageType;
import com.google.communication.synapse.security.scytale.SenderTrustedInfo;
import com.google.communication.synapse.security.scytale.UserDevice;
import com.google.communication.synapse.security.scytale.UserDevices;
import j$.time.Instant;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.BiConsumer$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwki implements bwkc {
    public static final cqce a = cqce.g("BugleE2eeEtouffee", "ScytaleCrypto");
    public final celq b;
    private final Context c;
    private final fcsu d;
    private final fcsu e;
    private final bwhk f;
    private final fcsu g;
    private final bwkr h;
    private final fcsu i;
    private final fcsu j;
    private final ains k;
    private final fcsu l;
    private final eygg m;
    private final bvur n;
    private final fcsu o;
    private final fcsu p;
    private final efnk q;
    private final fcsu r;
    private final fcsu s;
    private final eosc t;
    private final fcsu u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwki(Context context, fcsu fcsuVar, fcsu fcsuVar2, celq celqVar, bwhk bwhkVar, fcsu fcsuVar3, bwkr bwkrVar, fcsu fcsuVar4, fcsu fcsuVar5, ains ainsVar, fcsu fcsuVar6, eygg eyggVar, bvur bvurVar, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, eosc eoscVar, fcsu fcsuVar11) {
        this.c = context;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.b = celqVar;
        this.f = bwhkVar;
        this.g = fcsuVar3;
        this.h = bwkrVar;
        this.i = fcsuVar4;
        this.j = fcsuVar5;
        this.k = ainsVar;
        this.l = fcsuVar6;
        this.m = eyggVar;
        this.n = bvurVar;
        this.o = fcsuVar7;
        this.p = fcsuVar8;
        this.r = fcsuVar9;
        this.s = fcsuVar10;
        this.t = eoscVar;
        this.u = fcsuVar11;
        this.q = new efnk((dflp) fcsuVar11.b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static bwbw g(elxz elxzVar) {
        DecryptState decryptState = DecryptState.UNTRUSTED_IDENTITY_KEY;
        ReceiptError receiptError = ReceiptError.UNKNOWN;
        int iOrdinal = elxzVar.ordinal();
        if (iOrdinal == 1) {
            return bwbw.SENDERS_IDENTITY_INCORRECT;
        }
        if (iOrdinal == 2) {
            return bwbw.IDENTITY_VERIFICATION_RETRY_LIMIT_REACHED;
        }
        if (iOrdinal == 3) {
            return bwbw.SENDERS_USER_ID_INCORRECT;
        }
        throw new IllegalStateException("Invalid failed identity verification reason");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final bwkb h(chxo chxoVar, elxz elxzVar, Optional optional, btmj btmjVar) {
        if (btmjVar != null) {
            long j = ((chuh) chxoVar).i;
            long jIntValue = j - ((Integer) bwbt.w.e()).intValue();
            if (jIntValue <= btmjVar.k().toEpochMilli() && jIntValue <= ((btkn) optional.get()).k().toEpochMilli()) {
                cqbd cqbdVarE = a.e();
                n(cqbdVarE, chxoVar, optional);
                cqbdVarE.I("Message's identity wasn't successfully verified, dropping message.");
                cqbdVarE.B("remoteUser != null", true);
                cqbdVarE.z("messageMetadata.getReceivedTimestamp", j);
                cqbdVarE.A("remoteUser.getGuaranteedFreshAsOfTimestamp()", btmjVar.k());
                cqbdVarE.A("remoteInstance.get().getGuaranteedFreshAsOfTimestamp", ((btkn) optional.get()).k());
                cqbdVarE.r();
                m(chxoVar, elxzVar);
                return bwkb.e(g(elxzVar));
            }
        }
        bwgs bwgsVar = (bwgs) this.o.b();
        chuh chuhVar = (chuh) chxoVar;
        basd basdVar = chuhVar.a;
        if (!bwgsVar.a(basdVar)) {
            cqbd cqbdVarC = a.c();
            cqbdVarC.I("Exceeded max retry count for identity verification");
            cqbdVarC.h(basdVar);
            cqbdVarC.r();
            return bwkb.e(bwbw.IDENTITY_VERIFICATION_RETRY_LIMIT_REACHED);
        }
        cqbd cqbdVarC2 = a.c();
        n(cqbdVarC2, chxoVar, optional);
        cqbdVarC2.I("Received message from a new identity. Performing extra check");
        cqbdVarC2.A("reason", elxzVar);
        cqbdVarC2.r();
        this.f.b(chxoVar, chuhVar.b.d);
        return bwkb.e(bwbw.DECRYPTION_POSTPONED_FOR_IDENTITY_CHECK);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final bwkb i(String str, chxo chxoVar, NativeMessageEncryptorV2 nativeMessageEncryptorV2, basd basdVar, String str2, DecryptResult decryptResult, eyfx eyfxVar) {
        eyfu eyfuVar;
        boolean z;
        ChatMessage chatMessage;
        ReceiptInfo receipt = decryptResult.getReceipt();
        if (receipt == null) {
            return bwkb.d(eyfxVar, null);
        }
        if (TextUtils.isEmpty(str)) {
            a.r("Can't send message receipt, unknown local registration id");
            return eyfxVar == null ? bwkb.e(bwbw.LOCAL_REGISTRATION_ID_NOT_FOUND) : bwkb.d(eyfxVar, null);
        }
        try {
            eieu eieuVarK = eiiy.k("ScytaleCryptoImpl#createReceiptMessage");
            try {
                aubq aubqVar = ((chuh) chxoVar).b;
                String str3 = aubqVar.d;
                Instant instantOfEpochMilli = Instant.ofEpochMilli(((chuh) chxoVar).h);
                boolean z2 = ((chuh) chxoVar).e;
                eyfs eyfsVar = (eyfs) eyfv.a.createBuilder();
                String messageId = receipt.getMessageId();
                eyfsVar.copyOnWrite();
                eyfv eyfvVar = (eyfv) eyfsVar.instance;
                messageId.getClass();
                eyfvVar.b |= 1;
                eyfvVar.c = messageId;
                ReceiptError error = receipt.getError();
                DecryptState decryptState = DecryptState.UNTRUSTED_IDENTITY_KEY;
                ReceiptError receiptError = ReceiptError.UNKNOWN;
                int iOrdinal = error.ordinal();
                if (iOrdinal == 0) {
                    eyfuVar = eyfu.UNKNOWN;
                } else if (iOrdinal == 1) {
                    eyfuVar = eyfu.SUCCESS;
                } else if (iOrdinal == 2) {
                    eyfuVar = eyfu.FAILED_TO_DECRYPT;
                } else {
                    if (iOrdinal != 3) {
                        throw new AssertionError("Unknown enum value");
                    }
                    eyfuVar = eyfu.NOT_INTENDED_RECIPIENT;
                }
                eyfsVar.copyOnWrite();
                eyfv eyfvVar2 = (eyfv) eyfsVar.instance;
                eyfvVar2.d = eyfuVar.f;
                eyfvVar2.b |= 2;
                byte[] signature = receipt.getSignature();
                if (signature != null) {
                    evqs evqsVarX = evqs.x(signature);
                    eyfsVar.copyOnWrite();
                    eyfv eyfvVar3 = (eyfv) eyfsVar.instance;
                    eyfvVar3.b |= 4;
                    eyfvVar3.e = evqsVarX;
                }
                byte[] byteArray = ((eyfv) eyfsVar.build()).toByteArray();
                if (receipt.getError() == ReceiptError.SUCCESS) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(str2);
                    UserDevices[] userDevicesArr = new UserDevices[1];
                    z = false;
                    cczv cczvVar = alvx.a;
                    if (((Boolean) new alvv().get()).booleanValue()) {
                        str3 = aubqVar.d;
                    }
                    userDevicesArr[0] = new UserDevices(str3, arrayList);
                    ArrayList<UserDevices> arrayList2 = new ArrayList<>(Arrays.asList(userDevicesArr));
                    bwko bwkoVarA = this.h.a();
                    bwkoVarA.b(elss.SUCCESS_RECEIPT);
                    bwkq bwkqVarA = bwkoVarA.a();
                    eyfw eyfwVar = (eyfw) eyfx.a.createBuilder();
                    eyfwVar.copyOnWrite();
                    eyfx eyfxVar2 = (eyfx) eyfwVar.instance;
                    eyfxVar2.b |= 1;
                    eyfxVar2.c = "application/vnd.google.rcs.success";
                    evqs evqsVarX2 = evqs.x(byteArray);
                    eyfwVar.copyOnWrite();
                    eyfx eyfxVar3 = (eyfx) eyfwVar.instance;
                    eyfxVar3.b |= 4;
                    eyfxVar3.e = evqsVarX2;
                    eyfwVar.copyOnWrite();
                    eyfx eyfxVar4 = (eyfx) eyfwVar.instance;
                    str.getClass();
                    eyfxVar4.b |= 2;
                    eyfxVar4.d = str;
                    EncryptResult encryptResult = (EncryptResult) bwlb.a(nativeMessageEncryptorV2.encrypt(Scope.create(bwkqVarA), arrayList2, true, "", false, new PlaintextMessage(basd.e(basdVar), ((eyfx) eyfwVar.build()).toByteArray())));
                    ejyb.a(encryptResult.getMissingSessions().isEmpty());
                    SecureMessage encryptedData = encryptResult.getEncryptedData();
                    ejyb.e(encryptedData);
                    byteArray = encryptedData.getCipherText();
                } else {
                    z = false;
                }
                boolean z3 = (bwbv.h() && (receipt.getError().equals(ReceiptError.FAILED_TO_DECRYPT) || ((!bwbv.g() || !receipt.getError().equals(ReceiptError.OTK_NOT_TARGETED_TO_ME)) ? z : true)) && z2) ? true : z;
                eyfq eyfqVar = (eyfq) eyfr.a.createBuilder();
                evqs evqsVarX3 = evqs.x(byteArray);
                eyfqVar.copyOnWrite();
                eyfr eyfrVar = (eyfr) eyfqVar.instance;
                eyfrVar.b |= 1;
                eyfrVar.c = evqsVarX3;
                eyfqVar.copyOnWrite();
                eyfr eyfrVar2 = (eyfr) eyfqVar.instance;
                str.getClass();
                eyfrVar2.b |= 2;
                eyfrVar2.d = str;
                if (z3) {
                    eyfqVar.copyOnWrite();
                    eyfr eyfrVar3 = (eyfr) eyfqVar.instance;
                    eyfrVar3.b |= 4;
                    eyfrVar3.e = true;
                }
                eyfr eyfrVar4 = (eyfr) eyfqVar.build();
                String string = UUID.randomUUID().toString();
                if (this.n.p() && (receipt.getError().equals(ReceiptError.SUCCESS) || z3)) {
                    efkk efkkVar = efkk.DELIVERY;
                    efia efiaVar = new efia();
                    efiaVar.i(basd.e(basdVar));
                    efiaVar.l(efkkVar);
                    efiaVar.j(efkkVar.f);
                    efiaVar.k(instantOfEpochMilli);
                    efiaVar.g(eyfrVar4.toByteString());
                    efiaVar.a = (dflp) this.u.b();
                    chatMessage = new ChatMessage(ChatMessage.Type.MESSAGE_RECEIPT, ((efmy) this.q.b(efiaVar.m())).a.I(), string);
                } else {
                    chatMessage = new ChatMessage(receipt.getError() == ReceiptError.SUCCESS ? b() : (f() && bwbt.f()) ? ChatMessage.Type.ENCRYPTION_FTD : ChatMessage.Type.TEST_FAILURE, bwir.b(eyfrVar4, ((Boolean) bwbt.m.e()).booleanValue() ? (String) bwbt.n.e() : ""), string);
                }
                eieuVarK.close();
                return bwkb.d(eyfxVar, chatMessage);
            } finally {
            }
        } catch (efoc e) {
            a.s("Failed to serialize a message receipt.", e);
            return eyfxVar == null ? bwkb.e(bwbw.INVALID_FTD_RECEIPT) : bwkb.d(eyfxVar, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static eyfx j(DecryptResult decryptResult) {
        byte[] decryptedMessage = decryptResult.getDecryptedMessage();
        ejyb.e(decryptedMessage);
        return (eyfx) evsn.parseFrom(eyfx.a, decryptedMessage, evrr.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ArrayList k(ekot ekotVar, boolean z) {
        final ArrayList arrayList = new ArrayList();
        final int iA = bwbv.a(ekotVar.i(), z);
        Map.EL.forEach(ekotVar.w(), new BiConsumer() { // from class: bwkd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                int i = iA;
                ArrayList arrayList2 = arrayList;
                String str = (String) obj;
                Collection collection = (Collection) obj2;
                if (i == 1) {
                    arrayList2.add(new UserDevices(str, new ArrayList(collection)));
                    return;
                }
                cqbd cqbdVarC = bwki.a.c();
                cqbdVarC.I("Expanding the recipient.");
                cqbdVarC.y("multiplier", i);
                cqbdVarC.r();
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList2.add(new UserDevices(str, new ArrayList(collection)));
                }
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            }
        });
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ArrayList l(final String str) {
        String[] strArr = bton.a;
        btok btokVar = new btok(bton.a);
        btokVar.A("getKnownUserIdRepresentations");
        btom btomVar = new btom();
        btomVar.c(str);
        btokVar.k(new btol(btomVar));
        return (ArrayList) btokVar.b().E().map(new Function() { // from class: bwkf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                btnp btnpVar = (btnp) obj;
                btnpVar.aA(0, "remote_user_id");
                return new UserDevice(btnpVar.a, str);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toCollection(new Supplier() { // from class: bwkg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ArrayList();
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m(chxo chxoVar, elxz elxzVar) {
        ellg ellgVar = (ellg) ellh.a.createBuilder();
        ellf ellfVar = ellf.BUGLE_E2EE_IDENTITY_VERIFICATION_MESSAGE_DROPPED;
        ellgVar.copyOnWrite();
        ellh ellhVar = (ellh) ellgVar.instance;
        ellhVar.j = ellfVar.f11do;
        ellhVar.b |= 1;
        elxx elxxVar = (elxx) elya.a.createBuilder();
        String strE = basd.e(((chuh) chxoVar).a);
        elxxVar.copyOnWrite();
        elya elyaVar = (elya) elxxVar.instance;
        elyaVar.b |= 1;
        elyaVar.c = strE;
        elxxVar.copyOnWrite();
        elya elyaVar2 = (elya) elxxVar.instance;
        elyaVar2.d = elxzVar.i;
        elyaVar2.b |= 2;
        ellgVar.copyOnWrite();
        ellh ellhVar2 = (ellh) ellgVar.instance;
        elya elyaVar3 = (elya) elxxVar.build();
        elyaVar3.getClass();
        ellhVar2.ab = elyaVar3;
        ellhVar2.c |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
        ((aill) this.j.b()).j(ellgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void n(cqbd cqbdVar, chxo chxoVar, Optional optional) {
        chuh chuhVar = (chuh) chxoVar;
        cqbdVar.M("remoteUserId", chuhVar.b.d);
        cqbdVar.A("rcsMessageId", chuhVar.a);
        cqbdVar.z("receivedTimestamp", chuhVar.i);
        if (!optional.isPresent()) {
            cqbdVar.A("remoteInstance", "empty");
            return;
        }
        cqbdVar.A("remoteInstance.lastModifiedTimestamp", ((btkn) optional.get()).m());
        cqbdVar.A("remoteInstance.guaranteedFreshAsOfTimestamp", ((btkn) optional.get()).k());
        cqbdVar.A("remoteIdentityKey", ((btkn) optional.get()).q());
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0168 A[Catch: all -> 0x068e, TRY_LEAVE, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x001c, B:8:0x0021, B:11:0x0029, B:14:0x0031, B:16:0x0070, B:81:0x0168, B:85:0x017a, B:87:0x01b7, B:89:0x01c0, B:92:0x01ce, B:94:0x0208, B:96:0x020d, B:98:0x0231, B:101:0x0248, B:103:0x028d, B:108:0x02cb, B:104:0x02aa, B:106:0x02be, B:107:0x02c8, B:111:0x02d3, B:112:0x02e9, B:121:0x0368, B:122:0x036b, B:204:0x0565, B:130:0x0388, B:133:0x03a3, B:134:0x03b0, B:137:0x03b7, B:141:0x03cf, B:143:0x03d5, B:153:0x046e, B:164:0x0480, B:163:0x047d, B:166:0x0488, B:171:0x0491, B:178:0x049c, B:177:0x0499, B:179:0x049d, B:181:0x04b3, B:184:0x04bb, B:186:0x04c1, B:188:0x04c9, B:189:0x04e7, B:191:0x04ed, B:193:0x04f4, B:201:0x053e, B:196:0x052d, B:198:0x0535, B:202:0x0550, B:208:0x056e, B:212:0x0579, B:221:0x058c, B:220:0x0589, B:226:0x0591, B:235:0x05bd, B:234:0x05ba, B:238:0x05c4, B:241:0x05e5, B:244:0x0618, B:246:0x0626, B:249:0x063f, B:258:0x0682, B:257:0x067f, B:19:0x007d, B:21:0x009e, B:24:0x00a5, B:26:0x00c5, B:28:0x00cd, B:30:0x00d2, B:32:0x00d6, B:33:0x00d8, B:35:0x00dd, B:37:0x00e1, B:38:0x00e3, B:40:0x00ee, B:42:0x00f4, B:44:0x00f8, B:46:0x00fc, B:47:0x00fe, B:49:0x010a, B:50:0x010c, B:61:0x0125, B:62:0x0127, B:64:0x0134, B:78:0x015b, B:79:0x015d, B:72:0x014b, B:73:0x014e, B:74:0x0151, B:75:0x0154, B:76:0x0157, B:56:0x0118, B:57:0x011b, B:58:0x011e, B:59:0x0121, B:265:0x068d, B:264:0x068a, B:15:0x006c, B:261:0x0685, B:135:0x03b1, B:136:0x03b6, B:132:0x038f, B:93:0x01e1, B:174:0x0494, B:86:0x0180, B:231:0x05b5, B:160:0x0478, B:254:0x067a), top: B:281:0x0005, inners: #1, #4, #7, #9, #10, #13, #14, #15, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0178  */
    @Override // defpackage.bwkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized bwkb a(String str, eyfr eyfrVar, chxo chxoVar, NativeMessageEncryptorV2 nativeMessageEncryptorV2) {
        ReceiptInfo receiptInfo;
        DecryptResult decryptResult;
        byte[] bArrI;
        basd basdVar;
        Throwable th;
        DecryptResult decryptResult2;
        NativeMessageEncryptorV2 nativeMessageEncryptorV22;
        eyfx eyfxVar;
        String str2;
        eieu eieuVar;
        ecem.b();
        this.m.b();
        byte[] bArrI2 = eyfrVar.c.I();
        final String str3 = eyfrVar.d;
        if (str3.isEmpty()) {
            if ((eyfrVar.b & 2) != 0) {
                return bwkb.e(bwbw.EMPTY_SENDER_REGISTRATION_ID);
            }
            return bwkb.e(bwbw.SENDER_REGISTRATION_ID_NOT_SET);
        }
        final basd basdVar2 = ((chuh) chxoVar).a;
        final aubq aubqVar = ((chuh) chxoVar).b;
        final String str4 = ((chuh) chxoVar).j;
        bsmq bsmqVarA = bsmv.a();
        bsmqVarA.A("getSavedDecryptResult");
        bslm bslmVar = bsmv.c.d;
        bsmqVarA.c(bslmVar);
        bsmqVarA.d(new Function() { // from class: bwot
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsmu bsmuVar = (bsmu) obj;
                bsmuVar.e(aubqVar.d);
                bsmuVar.d(basdVar2);
                bsmuVar.ap(new dqpj("pending_incoming_message_rcs_table.content_type", 1, String.valueOf(str4)));
                bsmuVar.b(bvdv.DECRYPTED);
                return bsmuVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bsln bslnVar = (bsln) bsmqVarA.b().q(bslmVar);
        try {
            ekgb ekgbVarE = bslnVar.e();
            bslnVar.close();
            if (ekgbVarE.isEmpty()) {
                decryptResult = null;
                if (decryptResult == null) {
                    return i(str, chxoVar, nativeMessageEncryptorV2, basdVar2, str3, decryptResult, j(decryptResult));
                }
                final chxo chxoVar2 = chxoVar;
                eieu eieuVarK = eiiy.k("ScytaleCryptoImpl#decryptRemoteInstanceRetrieval");
                try {
                    final celq celqVar = this.b;
                    final Optional optional = (Optional) dqru.g(btmf.b(), "RemoteInstanceDatabaseOperations#getRemoteInstanceAndFixTimestampIfNeeded", new dqsh(new ejxr() { // from class: cekx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: E */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.ejxr
                        public final Object get() {
                            btma btmaVarA = btmf.a();
                            btmaVarA.A("getRemoteInstanceAndFixTimestampIfNeeded");
                            final String str5 = str3;
                            btmaVarA.k(new btmd((btme) new Function() { // from class: celo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    btme btmeVar = (btme) obj;
                                    btmeVar.b(str5);
                                    return btmeVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }.apply(new btme())));
                            btmaVarA.y(1);
                            ekgb ekgbVarZ = btmaVarA.b().z();
                            return ekgbVarZ.isEmpty() ? Optional.empty() : Optional.of((btkn) ekgbVarZ.get(0));
                        }
                    }), new dqsf(new Function() { // from class: ceky
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            Optional optional2 = (Optional) obj;
                            boolean z = false;
                            if (optional2.isPresent()) {
                                celq celqVar2 = celqVar;
                                btkn btknVar = (btkn) optional2.get();
                                Instant instantF = celqVar2.c.f();
                                if (btknVar.m().isAfter(instantF) || btknVar.k().isAfter(instantF)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }), new dqsg(new Function() { // from class: cekz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            final btkn btknVar = (btkn) ((Optional) obj).get();
                            Instant instantF = celqVar.c.f();
                            btkq btkqVar = new btkq();
                            BitSet bitSet = btknVar.cL;
                            btkqVar.az = bitSet == null ? null : (BitSet) bitSet.clone();
                            BitSet bitSet2 = btkqVar.az;
                            boolean z = false;
                            if (bitSet2 == null || bitSet2.get(0)) {
                                btkqVar.a = btknVar.n();
                            }
                            BitSet bitSet3 = btkqVar.az;
                            boolean z2 = true;
                            if (bitSet3 == null || bitSet3.get(1)) {
                                btkqVar.b = btknVar.o();
                            }
                            BitSet bitSet4 = btkqVar.az;
                            if (bitSet4 == null || bitSet4.get(2)) {
                                btkqVar.c = btknVar.p();
                            }
                            BitSet bitSet5 = btkqVar.az;
                            if (bitSet5 == null || bitSet5.get(3)) {
                                btknVar.aA(3, "messages_feature_hash");
                                btkqVar.d = btknVar.d;
                            }
                            BitSet bitSet6 = btkqVar.az;
                            if (bitSet6 == null || bitSet6.get(4)) {
                                btkqVar.e = btknVar.m();
                            }
                            BitSet bitSet7 = btkqVar.az;
                            if (bitSet7 == null || bitSet7.get(5)) {
                                btkqVar.f = btknVar.q();
                            }
                            BitSet bitSet8 = btkqVar.az;
                            if (bitSet8 == null || bitSet8.get(6)) {
                                btknVar.aA(6, "updated_at_hash");
                                btkqVar.g = btknVar.g;
                            }
                            BitSet bitSet9 = btkqVar.az;
                            if (bitSet9 == null || bitSet9.get(7)) {
                                btkqVar.h = btknVar.k();
                            }
                            BitSet bitSet10 = btkqVar.az;
                            if (bitSet10 == null || bitSet10.get(8)) {
                                btknVar.aA(8, "is_updated_at_hash_valid");
                                btkqVar.i = btknVar.i;
                            }
                            String[] strArr = btmf.a;
                            btmc btmcVar = new btmc();
                            btmcVar.ap("ensureTimestampsAreNotFromFuture");
                            if (btknVar.m().isAfter(instantF)) {
                                cqbd cqbdVarE = celq.a.e();
                                cqbdVarE.I("LastModifiedTimestamp is in the future, correcting it.");
                                cqbdVarE.M("registrationId", btknVar.n());
                                cqbdVarE.A("now", instantF);
                                cqbdVarE.A("lastModifiedTimestamp", btknVar.m());
                                cqbdVarE.r();
                                btmcVar.f(Instant.EPOCH);
                                btkqVar.g(Instant.EPOCH);
                                z = true;
                            }
                            if (btknVar.k().isAfter(instantF)) {
                                cqbd cqbdVarE2 = celq.a.e();
                                cqbdVarE2.I("GuaranteedFreshAsOfTimestamp is in the future, correcting it.");
                                cqbdVarE2.M("registrationId", btknVar.n());
                                cqbdVarE2.A("now", instantF);
                                cqbdVarE2.A("guaranteedFreshAsOfTimestamp", btknVar.k());
                                cqbdVarE2.r();
                                btmcVar.c(Instant.EPOCH);
                                btkqVar.b(Instant.EPOCH);
                            } else {
                                z2 = z;
                            }
                            ejwl.m(z2, "should not be possible for update to be false");
                            btmcVar.h(new Function() { // from class: cela
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    btme btmeVar = (btme) obj2;
                                    btmeVar.b(btknVar.n());
                                    return btmeVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            btmcVar.b().e();
                            final String strN = btknVar.n();
                            String[] strArr2 = btnj.a;
                            btng btngVar = new btng();
                            btngVar.ap("zeroTimestampOfAllPhoneNumbersForRegistration");
                            Instant instant = Instant.EPOCH;
                            if (instant == null) {
                                btngVar.a.putNull("guaranteed_fresh_as_of_timestamp");
                            } else {
                                btngVar.a.put("guaranteed_fresh_as_of_timestamp", Long.valueOf(bart.a(instant)));
                            }
                            Instant instant2 = Instant.EPOCH;
                            if (instant2 == null) {
                                btngVar.a.putNull("last_modified_timestamp");
                            } else {
                                btngVar.a.put("last_modified_timestamp", Long.valueOf(bart.a(instant2)));
                            }
                            btngVar.af(new btnh((btni) new Function() { // from class: celd
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    btni btniVar = (btni) obj2;
                                    String[] strArr3 = bton.a;
                                    btok btokVar = new btok(bton.a);
                                    final String str5 = strN;
                                    btokVar.d(new Function() { // from class: cele
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj3) {
                                            btom btomVar = (btom) obj3;
                                            btomVar.c(str5);
                                            return btomVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    btokVar.c(bton.c.a);
                                    btniVar.ap(new dqpk("remote_user_id_info_table.remote_user_id", 3, btokVar.b()));
                                    return btniVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }.apply(new btni())));
                            btngVar.b().e();
                            return Optional.of(btkqVar.a());
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }));
                    final btmj btmjVarA = btnj.a(((chuh) chxoVar2).b.d);
                    eieuVarK.close();
                    if (!optional.isEmpty() && ((btkn) optional.get()).q() != null) {
                        byte[] bArrQ = ((btkn) optional.get()).q();
                        bArrQ.getClass();
                        eieu eieuVarK2 = eiiy.k("ScytaleCryptoImpl#checkIfQueueHasEarlierMessages");
                        try {
                            final aubq aubqVar2 = ((chuh) chxoVar2).b;
                            final String str5 = aubqVar2.d;
                            final long j = ((chuh) chxoVar2).h;
                            bsmq bsmqVarA2 = bsmv.a();
                            bsmqVarA2.A("earlierPendingMessagesExistFor1");
                            bsmqVarA2.d(new Function() { // from class: bwhf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    bsmu bsmuVar = (bsmu) obj;
                                    bsmuVar.e(bwhk.a(aubqVar2, str5));
                                    bsmuVar.c(bvdv.WAITING_PRIOR_MESSAGE, bvdv.WAITING_IDENTITY_VERIFICATION);
                                    bsmuVar.ap(new dqty("pending_incoming_message_rcs_table.sent_timestamp", 8, Long.valueOf(j)));
                                    return bsmuVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            boolean zU = bsmqVarA2.b().U();
                            eieuVarK2.close();
                            if (zU) {
                                cqce cqceVar = a;
                                cqbd cqbdVarC = cqceVar.c();
                                n(cqbdVarC, chxoVar2, optional);
                                cqbdVarC.I("Queueing a message, because identity is being refreshed.");
                                cqbdVarC.M("senderRegistrationId", str3);
                                cqbdVarC.r();
                                if (!((bwgs) this.o.b()).a(basdVar2)) {
                                    cqbd cqbdVarC2 = cqceVar.c();
                                    cqbdVarC2.I("Exceeded max retry count for identity verification");
                                    cqbdVarC2.h(basdVar2);
                                    cqbdVarC2.r();
                                    return bwkb.e(bwbw.IDENTITY_VERIFICATION_RETRY_LIMIT_REACHED);
                                }
                                bwhk bwhkVar = this.f;
                                aubq aubqVar3 = ((chuh) chxoVar2).b;
                                String str6 = aubqVar3.d;
                                ekrg ekrgVar = bwhk.a;
                                ekrw ekrwVarF = ekrgVar.f();
                                ekrz ekrzVar = eksq.a;
                                ekrwVarF.X(ekrzVar, "BugleE2eeEtouffee");
                                ekrd ekrdVar = (ekrd) ekrwVarF;
                                ekrdVar.X(cqnc.I, str6);
                                ekrdVar.X(cqnc.f, ((chuh) chxoVar2).a);
                                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/IdentityVerificationPendingMessageProcessor", "queueMessage", 462, "IdentityVerificationPendingMessageProcessor.java")).s("Queueing incoming message because another message is undergoing identity verification. receivedTimestamp: %d", ((chuh) chxoVar2).i);
                                if (!bwhk.e(chxoVar2, false)) {
                                    ekrw ekrwVarH = ekrgVar.h();
                                    ekrwVarH.X(ekrzVar, "BugleE2eeEtouffee");
                                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/IdentityVerificationPendingMessageProcessor", "queueMessage", 471, "IdentityVerificationPendingMessageProcessor.java")).q("Skip queuing. The message is already in the queue.");
                                } else if (((Boolean) ((cczi) bwbt.v.get()).e()).booleanValue()) {
                                    bwhkVar.d(bwhkVar.j.b(aubqVar3), str6);
                                } else {
                                    bwhkVar.c(str6);
                                }
                                return bwkb.e(bwbw.DECRYPTION_IS_QUEUED);
                            }
                            cqce cqceVar2 = a;
                            cqbd cqbdVarC3 = cqceVar2.c();
                            n(cqbdVarC3, chxoVar2, optional);
                            cqbdVarC3.I("Decrypting incoming message");
                            cqbdVarC3.M("senderRegistrationId", str3);
                            cqbdVarC3.r();
                            try {
                                SecureMessage secureMessage = new SecureMessage(basd.e(basdVar2), SecureMessageType.SECURE, bArrI2);
                                eieu eieuVarK3 = eiiy.k("ScytaleCryptoImpl#decrypt");
                                try {
                                    if (bwbv.g()) {
                                        try {
                                            decryptResult2 = (DecryptResult) bwlb.a(nativeMessageEncryptorV2.decryptV2(Scope.create(this.h.b()), new UserDevice(((chuh) chxoVar2).b.d, str3), new SenderTrustedInfo(bArrQ, l(str3)), secureMessage, 0L, true, true));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            basdVar = basdVar2;
                                            try {
                                                eieuVarK3.close();
                                                throw th;
                                            } catch (Throwable th3) {
                                                try {
                                                    th.addSuppressed(th3);
                                                    throw th;
                                                } catch (fbtf e) {
                                                    e = e;
                                                    cqbd cqbdVarE = a.e();
                                                    cqbdVarE.I("Undecryptable message received. Could not decrypt.");
                                                    cqbdVarE.A("status", e.toString());
                                                    cqbdVarE.h(basdVar);
                                                    cqbdVarE.r();
                                                    return bwkb.e(bwbw.SCYTALE_FAILURE);
                                                }
                                            }
                                        }
                                    } else {
                                        decryptResult2 = (DecryptResult) bwlb.a(nativeMessageEncryptorV2.decrypt(Scope.create(this.h.b()), new UserDevice(((chuh) chxoVar2).b.d, str3), new SenderTrustedInfo(bArrQ, l(str3)), secureMessage, 0L));
                                    }
                                    eieuVarK3.close();
                                    DecryptState decryptState = DecryptState.UNTRUSTED_IDENTITY_KEY;
                                    ReceiptError receiptError = ReceiptError.UNKNOWN;
                                    int iOrdinal = decryptResult2.getStatus().ordinal();
                                    if (iOrdinal == 0) {
                                        return h(chxoVar2, elxz.SENDERS_IDENTITY_INCORRECT, optional, btmjVarA);
                                    }
                                    if (iOrdinal == 1) {
                                        return h(chxoVar2, elxz.SENDERS_USER_ID_INCORRECT, optional, btmjVarA);
                                    }
                                    if (iOrdinal == 2) {
                                        cqbd cqbdVarE2 = cqceVar2.e();
                                        cqbdVarE2.I("Undecryptable message received. Could not decrypt.");
                                        cqbdVarE2.h(basdVar2);
                                        cqbdVarE2.r();
                                        ReceiptInfo receipt = decryptResult2.getReceipt();
                                        if (receipt == null) {
                                            return bwkb.e(bwbw.FTD_WITHOUT_RECEIPT);
                                        }
                                        if (bwbv.g() && receipt.getError() == ReceiptError.OTK_NOT_TARGETED_TO_ME) {
                                            cqbd cqbdVarE3 = cqceVar2.e();
                                            cqbdVarE3.I("Receipt error: message is not for me.");
                                            cqbdVarE3.h(basdVar2);
                                            cqbdVarE3.r();
                                            this.k.e("Bugle.Etouffee.MonitoredNonExceptionalStates", bwby.a(3));
                                        } else if (bwbv.f() && ((chuh) chxoVar2).e) {
                                            cqce cqceVar3 = bwnt.a;
                                            cqbd cqbdVarA = cqceVar3.a();
                                            cqbdVarA.I("Queueing incoming message due to FTD.");
                                            cqbdVarA.z("receivedTimestamp", ((chuh) chxoVar2).i);
                                            cqbdVarA.h(((chuh) chxoVar2).a);
                                            String str7 = ((chuh) chxoVar2).j;
                                            cqbdVarA.A("contentType", str7);
                                            cqbdVarA.r();
                                            if (!TextUtils.isEmpty(str7) && (dfqb.b.h(str7) || efne.b.h(str7))) {
                                                bsjy bsjyVar = new bsjy();
                                                chxoVar2.G(bsjyVar);
                                                bsjyVar.k(bvdv.FAILED_TO_DECRYPT);
                                                bsjyVar.b();
                                            } else {
                                                cqbd cqbdVarC4 = cqceVar3.c();
                                                cqbdVarC4.I("Skip storing message as pending");
                                                cqbdVarC4.A("contentType", str7);
                                                cqbdVarC4.r();
                                            }
                                        }
                                        nativeMessageEncryptorV22 = nativeMessageEncryptorV2;
                                        eyfxVar = null;
                                        str2 = str;
                                    } else if (iOrdinal != 3) {
                                        str2 = str;
                                        nativeMessageEncryptorV22 = nativeMessageEncryptorV2;
                                        eyfxVar = null;
                                    } else {
                                        eieuVarK = eiiy.k("ScytaleCryptoImpl#verifyAndFixConversationState");
                                        try {
                                            Runnable runnable = new Runnable() { // from class: bwkh
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    bwki bwkiVar = this.a;
                                                    chxo chxoVar3 = chxoVar2;
                                                    basd basdVar3 = basdVar2;
                                                    Optional optional2 = optional;
                                                    btmj btmjVar = btmjVarA;
                                                    if (!bwbv.g()) {
                                                        if (((btkn) optional2.get()).o()) {
                                                            if (btmjVar != null) {
                                                                bwkiVar.d(btmjVar);
                                                                return;
                                                            }
                                                            return;
                                                        } else {
                                                            cqbd cqbdVarE4 = bwki.a.e();
                                                            cqbdVarE4.I("Received a message from a valid identity which doesn't have 'encryption', enabling it");
                                                            cqbdVarE4.h(basdVar3);
                                                            cqbdVarE4.M("remoteUserId", ((chuh) chxoVar3).b.d);
                                                            cqbdVarE4.r();
                                                            bwkiVar.b.g((btkn) optional2.get());
                                                            return;
                                                        }
                                                    }
                                                    if (optional2.isEmpty()) {
                                                        bwki.a.r("Remote instance is not present. Skip fixing.");
                                                        return;
                                                    }
                                                    btkn btknVar = (btkn) optional2.get();
                                                    boolean zO = btknVar.o();
                                                    chuh chuhVar = (chuh) chxoVar3;
                                                    if (!chuhVar.e) {
                                                        if (zO) {
                                                            if (btmjVar != null) {
                                                                bwkiVar.d(btmjVar);
                                                                return;
                                                            }
                                                            return;
                                                        } else {
                                                            cqbd cqbdVarE5 = bwki.a.e();
                                                            cqbdVarE5.I("Received a message from a valid identity which doesn't have 'encryption', enabling it");
                                                            cqbdVarE5.h(basdVar3);
                                                            cqbdVarE5.M("remoteUserId", chuhVar.b.d);
                                                            cqbdVarE5.r();
                                                            bwkiVar.b.g(btknVar);
                                                            return;
                                                        }
                                                    }
                                                    boolean zP = btknVar.p();
                                                    if (zO && zP) {
                                                        bwkiVar.e(chxoVar3, bwvi.ATTEMPT_UPGRADE_NON_E2EE_GROUP_RECEIVE_DECRYPTABLE);
                                                        return;
                                                    }
                                                    cqbd cqbdVarE6 = bwki.a.e();
                                                    cqbdVarE6.I("Received a valid encrypted message in a group from an identity which does not have encryption");
                                                    cqbdVarE6.h(basdVar3);
                                                    cqbdVarE6.M("remoteUserId", chuhVar.b.d);
                                                    cqbdVarE6.r();
                                                    bwkiVar.b.h(btknVar, true);
                                                    bwkiVar.e(chxoVar3, bwvi.UPGRADE_GROUP_RECEIVE_DECRYPTABLE);
                                                }
                                            };
                                            basdVar2 = basdVar2;
                                            chxoVar2 = chxoVar2;
                                            auvh.h(eijx.f(runnable, this.t));
                                            eieuVarK.close();
                                            bwgs bwgsVar = (bwgs) this.o.b();
                                            synchronized (bwgsVar.a) {
                                                bwgsVar.b.remove(basdVar2);
                                            }
                                            eyfx eyfxVarJ = j(decryptResult2);
                                            boolean zF = dfqb.f(eyfxVarJ.c);
                                            boolean zEquals = "application/im-iscomposing+xml".equals(eyfxVarJ.c);
                                            if (!zF && !zEquals) {
                                                if (decryptResult2.getDecryptedMessage() != null) {
                                                    eieu eieuVarK4 = eiiy.k("ScytaleCryptoImpl#storeDecryptedMessage");
                                                    try {
                                                        aubq aubqVar4 = ((chuh) chxoVar2).b;
                                                        aubq aubqVar5 = ((chuh) chxoVar2).c;
                                                        String str8 = ((chuh) chxoVar2).j;
                                                        long j2 = ((chuh) chxoVar2).i;
                                                        decryptResult2.getClass();
                                                        if (dfqb.b.h(str8) || efne.b.h(str8)) {
                                                            ekrd ekrdVar2 = (ekrd) bwov.b.h();
                                                            ekrdVar2.X(cqnc.e, basdVar2.b);
                                                            ekrdVar2.X(cqnc.B, str8);
                                                            eieuVar = eieuVarK4;
                                                            try {
                                                                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/incoming/DecryptedMessages", "store", 41, "DecryptedMessages.kt")).q("Store the decrypted message.");
                                                                byte[] bArrEncode = Base64.encode(new bwoq().apply(decryptResult2).toByteArray(), 3);
                                                                bsjy bsjyVar2 = new bsjy();
                                                                bsjyVar2.p(aubqVar4.d);
                                                                bsjyVar2.m(basdVar2);
                                                                bsjyVar2.d(str8);
                                                                bsjyVar2.k(bvdv.DECRYPTED);
                                                                bArrEncode.getClass();
                                                                bsjyVar2.l(new String(bArrEncode, fdfy.a));
                                                                bsjyVar2.n(j2);
                                                                bsjyVar2.q(aubqVar5.d);
                                                                bsjyVar2.b();
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                Throwable th5 = th;
                                                                try {
                                                                    eieuVar.close();
                                                                    throw th5;
                                                                } catch (Throwable th6) {
                                                                    th5.addSuppressed(th6);
                                                                    throw th5;
                                                                }
                                                            }
                                                        } else {
                                                            eieuVar = eieuVarK4;
                                                        }
                                                        eieuVar.close();
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        eieuVar = eieuVarK4;
                                                    }
                                                }
                                                str2 = str;
                                                nativeMessageEncryptorV22 = nativeMessageEncryptorV2;
                                                eyfxVar = eyfxVarJ;
                                            }
                                            return bwkb.d(eyfxVarJ, null);
                                        } finally {
                                        }
                                    }
                                    return i(str2, chxoVar2, nativeMessageEncryptorV22, basdVar2, str3, decryptResult2, eyfxVar);
                                } catch (Throwable th8) {
                                    basdVar = basdVar2;
                                    th = th8;
                                }
                            } catch (fbtf e2) {
                                e = e2;
                                basdVar = basdVar2;
                            }
                        } finally {
                        }
                    }
                    if (btmjVarA != null) {
                        long j3 = ((chuh) chxoVar2).i;
                        if (j3 - ((Integer) bwbt.w.e()).intValue() <= btmjVarA.k().toEpochMilli()) {
                            cqbd cqbdVarE4 = a.e();
                            n(cqbdVarE4, chxoVar2, optional);
                            cqbdVarE4.I("Phone # was refreshed, but it didn't have any identities in Tachyon.");
                            cqbdVarE4.B("remoteUser != null", true);
                            cqbdVarE4.z("messageMetadata.getReceivedTimestamp", j3);
                            cqbdVarE4.A("remoteUser.getGuaranteedFreshAsOfTimestamp", btmjVarA.k());
                            cqbdVarE4.r();
                            elxz elxzVar = elxz.SENDERS_USER_ID_INCORRECT;
                            m(chxoVar2, elxzVar);
                            return bwkb.e(g(elxzVar));
                        }
                    }
                    if (!((bwgs) this.o.b()).a(basdVar2)) {
                        cqbd cqbdVarC5 = a.c();
                        cqbdVarC5.I("Exceeded max retry count for identity verification");
                        cqbdVarC5.h(basdVar2);
                        cqbdVarC5.r();
                        return bwkb.e(bwbw.IDENTITY_VERIFICATION_RETRY_LIMIT_REACHED);
                    }
                    cqce cqceVar4 = a;
                    cqbd cqbdVarC6 = cqceVar4.c();
                    cqbdVarC6.I("Postponing reception of the message until identity verification RPC completes");
                    cqbdVarC6.h(basdVar2);
                    cqbdVarC6.r();
                    cqbd cqbdVarC7 = cqceVar4.c();
                    n(cqbdVarC7, chxoVar2, optional);
                    cqbdVarC7.I("Received a message, but remote user's identity is unknown. Performing an extra check.");
                    cqbdVarC7.M("senderRegistrationId", str3);
                    cqbdVarC7.r();
                    this.f.b(chxoVar2, ((chuh) chxoVar2).b.d);
                    return bwkb.e(bwbw.DECRYPTION_POSTPONED_FOR_IDENTITY_CHECK);
                } finally {
                    try {
                        eieuVarK.close();
                        throw th;
                    } catch (Throwable th9) {
                        th.addSuppressed(th9);
                    }
                }
            }
            ekgbVarE.getClass();
            String str9 = (String) fcva.N(ekgbVarE);
            cqbd cqbdVarC8 = bwov.a.c();
            cqbdVarC8.I("Found the previous decrypted result.");
            cqbdVarC8.h(basdVar2);
            cqbdVarC8.A("contentType", str4);
            cqbdVarC8.r();
            if (str9 != null && str9.length() != 0) {
                Charset charset = StandardCharsets.UTF_8;
                charset.getClass();
                byte[] bytes = str9.getBytes(charset);
                bytes.getClass();
                bwom bwomVar = (bwom) evsn.parseFrom(bwom.a, Base64.decode(bytes, 3));
                bwomVar.getClass();
                byte[] bArrI3 = (bwomVar.b & 1) != 0 ? bwomVar.d.I() : null;
                if ((bwomVar.b & 2) != 0) {
                    bwoy bwoyVar = bwomVar.e;
                    if (bwoyVar == null) {
                        bwoyVar = bwoy.a;
                    }
                    if ((bwoyVar.b & 1) != 0) {
                        bwoy bwoyVar2 = bwomVar.e;
                        if (bwoyVar2 == null) {
                            bwoyVar2 = bwoy.a;
                        }
                        bArrI = bwoyVar2.f.I();
                    } else {
                        bArrI = null;
                    }
                    bwoy bwoyVar3 = bwomVar.e;
                    String str10 = (bwoyVar3 == null ? bwoy.a : bwoyVar3).c;
                    if (bwoyVar3 == null) {
                        bwoyVar3 = bwoy.a;
                    }
                    long j4 = bwoyVar3.d;
                    ejvj ejvjVarFH = bwoq.b.fH();
                    bwoy bwoyVar4 = bwomVar.e;
                    if (bwoyVar4 == null) {
                        bwoyVar4 = bwoy.a;
                    }
                    int i = bwoyVar4.e;
                    bwow bwowVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? null : bwow.OTK_NOT_TARGETED_TO_ME : bwow.FAILED_TO_DECRYPT : bwow.SUCCESS : bwow.UNKNOWN_RECEIPT_ERROR;
                    if (bwowVar == null) {
                        bwowVar = bwow.UNRECOGNIZED;
                    }
                    receiptInfo = new ReceiptInfo(str10, j4, (ReceiptError) ejvjVarFH.fM(bwowVar), bArrI);
                } else {
                    receiptInfo = null;
                }
                ejvj ejvjVarFH2 = bwoq.a.fH();
                int i2 = bwomVar.c;
                bwor bworVar = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? null : bwor.DECRYPT_SUCCESS : bwor.FAIL_TO_DECRYPT : bwor.UNTRUSTED_USER_ID : bwor.UNTRUSTED_IDENTITY_KEY : bwor.UNKNOWN_DECRYPT_STATE;
                if (bworVar == null) {
                    bworVar = bwor.UNRECOGNIZED;
                }
                decryptResult = new DecryptResult((DecryptState) ejvjVarFH2.fM(bworVar), bArrI3, receiptInfo);
            }
            if (decryptResult == null) {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkc
    public final ChatMessage.Type b() {
        return (f() && bwbt.f()) ? ChatMessage.Type.ENCRYPTED_MESSAGE : ChatMessage.Type.TEST;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:102:0x0341 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:128:0x007f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:133:0x0271 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:88:0x031a */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Type inference failed for r3v35. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r5v11. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r5v16. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r8v6. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r8v9. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0239  */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.String] */
    @Override // defpackage.bwkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eyfr c(eyfx eyfxVar, final basd basdVar, String str, ekot ekotVar, boolean z, boolean z2, elss elssVar, NativeMessageEncryptorV2 nativeMessageEncryptorV2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ekot ekotVar2;
        eyfx eyfxVar2;
        NativeMessageEncryptorV2 nativeMessageEncryptorV22;
        EncryptResult encryptResult;
        boolean z7 = true;
        z7 = true;
        z7 = true;
        z7 = true;
        z7 = true;
        try {
            ecem.b();
            if (TextUtils.isEmpty(str)) {
                this.k.c("Bugle.Etouffee.Encryption.EmptyLocalRegistrationIdInScytaleEncrypt");
            }
            if (TextUtils.isEmpty(str)) {
                ((bwey) this.l.b()).e(basdVar, 3);
            }
            ekot ekotVar3 = ekotVar;
            boolean z8 = ekotVar3.z(str);
            ekotVar2 = ekotVar3;
            if (z8) {
                ekhy ekhyVar = new ekhy();
                for (Map.Entry entry : ekotVar3.u()) {
                    if (!str.equals(entry.getValue())) {
                        ekhyVar.c(entry);
                    }
                }
                ekib ekibVarA = ekhyVar.a();
                if (ekibVarA.A()) {
                    throw new bwka();
                }
                ((bwey) this.l.b()).e(basdVar, EnergyProfile.EVCONNECTOR_TYPE_OTHER);
                ekotVar2 = ekibVarA;
            }
            try {
            } catch (RuntimeException e) {
                e = e;
            }
        } catch (RuntimeException e2) {
            e = e2;
            z3 = true;
            z7 = false;
        }
        if (ekotVar2.A()) {
            this.k.e("Bugle.Etouffee.Encryption.Failure.Reason", 2);
            throw new bwjz();
        }
        this.m.b();
        baxe baxeVar = (baxe) this.e.b();
        basd basdVar2 = (basd) ((baxs) baxeVar.k.b()).b.get(basdVar);
        if (basdVar2 == null) {
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("MDO::getOriginalRcsMessageIdFor");
            brdrVarD.h(new Function() { // from class: baut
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
                    cqce cqceVar = baxe.a;
                    brecVar.N(basdVar);
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdrVarD.e(new Function() { // from class: bauv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    cqce cqceVar = baxe.a;
                    return new brao[]{((bran) obj).R};
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brap brapVar = (brap) brdrVarD.b().q(MessagesTable.c.R);
            try {
                ekgb ekgbVarX = brapVar.x();
                brapVar.close();
                if (ekgbVarX.isEmpty()) {
                    basdVar2 = basd.a;
                } else {
                    basdVar2 = (basd) ekgbVarX.get(0);
                    ((baxs) baxeVar.k.b()).a(basdVar, basdVar2);
                }
            } finally {
            }
        }
        if (basdVar2.equals(basdVar)) {
            basdVar2 = basd.a;
        }
        cqbd cqbdVarC = a.c();
        cqbdVarC.I("Encrypting outgoing clearText");
        cqbdVarC.N("normalizedDestination", ekotVar2);
        cqbdVarC.h(basdVar);
        cqbdVarC.A("originalRcsMessageId", basdVar2);
        cqbdVarC.B("isReceipt", z);
        cqbdVarC.r();
        if (!z) {
            try {
                if (ejwh.a(basdVar2, basd.a)) {
                    nativeMessageEncryptorV22 = nativeMessageEncryptorV2;
                    eyfxVar2 = eyfxVar;
                } else {
                    bwmz bwmzVar = (bwmz) this.p.b();
                    eyga eygaVar = eyfxVar.f;
                    if (eygaVar == null) {
                        eygaVar = eyga.a;
                    }
                    civa civaVar = civa.ETOUFFEE_NAMESPACE;
                    if (eygaVar.b(civaVar.q)) {
                        String str2 = (String) bwmz.b(eygaVar).orElseThrow(new Supplier() { // from class: bwmy
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return new IllegalArgumentException("Missing recipient from the headers.");
                            }
                        });
                        String str3 = (String) civb.a(eygaVar, civaVar, "registration").orElseThrow(new Supplier() { // from class: bwmx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return new IllegalArgumentException("Missing recipient registration from the headers.");
                            }
                        });
                        if (!ekotVar2.c(str2).contains(str3)) {
                            throw new IllegalArgumentException("Invalid registration from the headers.");
                        }
                        Scope scopeCreate = Scope.create(((bwkr) bwmzVar.h.b()).b());
                        String str4 = basdVar2.b;
                        if (TextUtils.isEmpty(str4)) {
                            throw new IllegalArgumentException("Empty originalRcsMessageId");
                        }
                        bwmz.a.m("Enhance the retry message with otk.");
                        UserDevice userDevice = new UserDevice(str2, str3);
                        nativeMessageEncryptorV22 = nativeMessageEncryptorV2;
                        byte[] bArrEncode = Base64.encode((byte[]) bwlb.a(nativeMessageEncryptorV22.getMessageOneTimeKey(scopeCreate, userDevice, str4)), 3);
                        civc civcVarB = civc.b(eygaVar);
                        civcVarB.e(civaVar, "original-message-id", str4);
                        civcVarB.e(civaVar, "otk", new String(bArrEncode, StandardCharsets.UTF_8));
                        eyfw eyfwVar = (eyfw) eyfxVar.toBuilder();
                        eyga eygaVarC = civcVarB.c();
                        eyfwVar.copyOnWrite();
                        eyfx eyfxVar3 = (eyfx) eyfwVar.instance;
                        eygaVarC.getClass();
                        eyfxVar3.f = eygaVarC;
                        eyfxVar3.b |= 8;
                        eyfxVar2 = (eyfx) eyfwVar.build();
                        z7 = "otk";
                    } else {
                        try {
                            bwmz.a.m("The retry message does not contain etouffee namespace.");
                            ((ains) bwmzVar.j.b()).e("Bugle.Etouffee.MonitoredNonExceptionalStates", bwby.a(1));
                            String str5 = basdVar2.b;
                            if (TextUtils.isEmpty(str5)) {
                                throw new IllegalArgumentException("Empty originalRcsMessageId");
                            }
                            civc civcVarB2 = civc.b(eygaVar);
                            civcVarB2.e(civaVar, "original-rcs-message-id", str5);
                            eyfw eyfwVar2 = (eyfw) eyfxVar.toBuilder();
                            eyga eygaVarC2 = civcVarB2.c();
                            eyfwVar2.copyOnWrite();
                            eyfx eyfxVar4 = (eyfx) eyfwVar2.instance;
                            eygaVarC2.getClass();
                            eyfxVar4.f = eygaVarC2;
                            eyfxVar4.b |= 8;
                            eyfxVar2 = (eyfx) eyfwVar2.build();
                            nativeMessageEncryptorV22 = nativeMessageEncryptorV2;
                        } catch (RuntimeException e3) {
                            e = e3;
                            z3 = true;
                            z7 = false;
                        }
                    }
                }
                PlaintextMessage plaintextMessage = new PlaintextMessage(basd.e(basdVar), eyfxVar2.toByteArray());
                bwko bwkoVarA = this.h.a();
                bwkoVarA.b(elssVar);
                Scope scopeCreate2 = Scope.create(bwkoVarA.a());
                boolean z9 = z2 || ekotVar2.i() > 1;
                try {
                    if ((bwbv.e() || bwbv.c()) && !z && z9) {
                        z7 = false;
                        encryptResult = (EncryptResult) bwlb.a(nativeMessageEncryptorV22.encryptV2(scopeCreate2, k(ekotVar2, false), false, basdVar2.b, z2, plaintextMessage, bwbv.e(), bwbv.c()));
                    } else {
                        z7 = false;
                        encryptResult = (EncryptResult) bwlb.a(nativeMessageEncryptorV2.encrypt(scopeCreate2, k(ekotVar2, z), z, basdVar2.b, z2, plaintextMessage));
                    }
                    if (!encryptResult.getMissingSessions().isEmpty()) {
                        this.k.e("Bugle.Etouffee.Encryption.Failure.Reason", 3);
                        throw new bwit();
                    }
                    SecureMessage encryptedData = encryptResult.getEncryptedData();
                    ejyb.e(encryptedData);
                    eyfq eyfqVar = (eyfq) eyfr.a.createBuilder();
                    evqs evqsVarX = evqs.x(encryptedData.getCipherText());
                    eyfqVar.copyOnWrite();
                    eyfr eyfrVar = (eyfr) eyfqVar.instance;
                    eyfrVar.b |= 1;
                    eyfrVar.c = evqsVarX;
                    eyfqVar.copyOnWrite();
                    eyfr eyfrVar2 = (eyfr) eyfqVar.instance;
                    str.getClass();
                    eyfrVar2.b |= 2;
                    eyfrVar2.d = str;
                    return (eyfr) eyfqVar.build();
                } catch (RuntimeException e4) {
                    e = e4;
                    z3 = true;
                    if (e instanceof bwlo) {
                    }
                    if (e instanceof bwjz) {
                    }
                    if (e instanceof bwit) {
                    }
                    if (e instanceof bwka) {
                    }
                    throw new cmph(e);
                }
            } catch (RuntimeException e5) {
                e = e5;
                z7 = false;
                z3 = true;
                if (e instanceof bwlo) {
                }
                if (e instanceof bwjz) {
                }
                if (e instanceof bwit) {
                }
                if (e instanceof bwka) {
                }
                throw new cmph(e);
            }
        }
        if (e instanceof bwlo) {
            ((bwey) this.l.b()).e(basdVar, 82);
            z4 = z3;
        } else {
            z4 = z7;
        }
        if (e instanceof bwjz) {
            ((bwey) this.l.b()).e(basdVar, 4);
            z5 = z3;
        } else {
            z5 = z4;
        }
        if (e instanceof bwit) {
            ((bwey) this.l.b()).e(basdVar, 5);
            z6 = z3;
        } else {
            z6 = z5;
        }
        if (e instanceof bwka) {
            ((bwey) this.l.b()).e(basdVar, 84);
        } else if (!z6) {
            ((bwey) this.l.b()).e(basdVar, 83);
            throw e;
        }
        throw new cmph(e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(btmj btmjVar) {
        bojh bojhVarB = ((baqx) this.d.b()).b(btmjVar.m());
        if (bojhVarB == null || bojhVarB.m() == 1) {
            return;
        }
        ((aykj) this.i.b()).a(bojhVarB.C()).s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(final chxo chxoVar, bwvi bwviVar) {
        botb botbVarE = botm.e();
        botbVarE.A("updateGroupConversationEncryptionStatusIfNeeded");
        botbVarE.i(new Function() { // from class: bwke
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
                botlVar.E(((chuh) chxoVar).g);
                return botlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        ekgb ekgbVarZ = botbVarE.b().z();
        int size = ekgbVarZ.size();
        for (int i = 0; i < size; i++) {
            bojh bojhVar = (bojh) ekgbVarZ.get(i);
            if (bojhVar.m() != 1) {
                this.k.e("Bugle.Etouffee.Conversation.Encryption.Update", bwviVar.u);
                bwnu bwnuVar = (bwnu) bwnv.a.createBuilder();
                String string = bojhVar.C().toString();
                bwnuVar.copyOnWrite();
                bwnv bwnvVar = (bwnv) bwnuVar.instance;
                string.getClass();
                bwnvVar.c = string;
                String strB = ejwk.b(bojhVar.ae());
                bwnuVar.copyOnWrite();
                ((bwnv) bwnuVar.instance).d = strB;
                String strB2 = ejwk.b(bojhVar.T());
                bwnuVar.copyOnWrite();
                ((bwnv) bwnuVar.instance).e = strB2;
                aubq aubqVar = ((chuh) chxoVar).c;
                bwnuVar.copyOnWrite();
                bwnv bwnvVar2 = (bwnv) bwnuVar.instance;
                bwnvVar2.f = aubqVar;
                bwnvVar2.b |= 1;
                ((cazj) ((bwnw) this.s.b()).a.b()).g(cbcu.f("sync_group_then_encryption_status", (bwnv) bwnuVar.build()));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean f() {
        Context context = this.c;
        return !dhka.k(context) || dhka.g(context, "ChatSessionServiceVersions", 3);
    }
}
