package defpackage;

import android.text.TextUtils;
import androidx.car.app.hardware.info.EnergyProfile;
import com.android.vcard.VCardConstants;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityIdImpl;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cptg implements cpsm {
    public static final cqce a = cqce.g("BugleCms", "CmsMessagesFactoryImpl");
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/util/cloudstore/CmsMessagesFactoryImpl");
    public final eqnd c;
    public final cptv e;
    private final bbdl j;
    private final String k;
    private final Optional l;
    private final ains m;
    private final apom n;
    private final aqeg o;
    private final aqfo p;
    public boolean f = false;
    public Optional g = null;
    private ConversationIdType q = null;
    public final Supplier d = new cpte(this);
    private final Supplier h = new cptb(this);
    private final ejxr i = ejxx.a(new ejxr() { // from class: cpsw
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.ejxr
        public final Object get() {
            cptg cptgVar = this.a;
            try {
                cptv cptvVar = cptgVar.e;
                Optional optionalB = cptv.b(cptgVar.c, cptl.OBJECT_PAYLOAD_PART_ADDITIONAL_FIELDS.d);
                if (optionalB.isEmpty()) {
                    return epjf.a;
                }
                evqe evqeVar = ((eqnu) optionalB.get()).g;
                if (evqeVar == null) {
                    evqeVar = evqe.a;
                }
                return (epjf) cptvVar.a.a((epkh) evsn.parseFrom(epkh.a, evqeVar.c, evrr.a()), epjf.a);
            } catch (cpql e) {
                cqbd cqbdVarE = cptg.a.e();
                cqbdVarE.I("Message AdditionalFields decryption succeeded. Original exception is logged below.");
                cqbdVarE.A("object_cms_id", cptgVar.c.c);
                cqbdVarE.s(e);
                cptgVar.f = true;
                return (epjf) e.a;
            } catch (evtj e2) {
                cqbd cqbdVarE2 = cptg.a.e();
                cqbdVarE2.I("Failed to create AdditionalFields.");
                cqbdVarE2.A("object_cms_id", cptgVar.c.c);
                cqbdVarE2.s(e2);
                throw new cpsy(e2);
            }
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cptg(bbdl bbdlVar, cptv cptvVar, ains ainsVar, apom apomVar, aqeg aqegVar, aqfo aqfoVar, eqnd eqndVar, String str, Optional optional) {
        this.e = cptvVar;
        this.j = bbdlVar;
        this.m = ainsVar;
        this.k = str;
        this.l = optional;
        this.n = apomVar;
        this.o = aqegVar;
        this.p = aqfoVar;
        this.c = eqndVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bpvd e(epkz epkzVar) {
        String[] strArr = bpxj.a;
        bpvi bpviVar = new bpvi();
        bpviVar.o(epkzVar.b);
        bpviVar.f(epkzVar.c);
        bpviVar.m(epkzVar.d);
        bpviVar.h(epkzVar.e);
        bpviVar.i(epkzVar.g);
        bpviVar.j(epkzVar.f);
        return bpviVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private final ConversationIdType g(final String str) {
        ConversationIdType conversationIdTypeC;
        ConversationIdType conversationIdType;
        boolean zA = this.p.a();
        if (zA && (conversationIdType = this.q) != null) {
            return conversationIdType;
        }
        eieu eieuVarK = eiiy.k("CmsMessagesFactoryImpl#getBugleConversationId");
        try {
            if (zA) {
                botb botbVarE = botm.e();
                botbVarE.A("CmsMessagesFactoryImpl#getBugleConversationId");
                botbVarE.i(new Function() { // from class: cpso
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
                        botlVar.e(str);
                        return botlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                botbVarE.g(new Function() { // from class: cpsp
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
                ekgb ekgbVarZ = botbVarE.b().z();
                if (ekgbVarZ.size() != 1) {
                    throw new cpsx(String.format("Unable to get Conversation data for conversation_cms_id: %s, object_cms_id: %s", str, this.c.c));
                }
                conversationIdTypeC = ((bojh) ekgbVarZ.get(0)).C();
                this.q = conversationIdTypeC;
            } else {
                conversationIdTypeC = (ConversationIdType) botm.h(str, new Function() { // from class: cpsq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((bojh) obj).C();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }, new Supplier() { // from class: cpsr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        throw new cpsx(String.format("Unable to get Conversation data for conversation_cms_id: %s, object_cms_id: %s", str, this.a.c.c));
                    }
                });
            }
            eieuVarK.close();
            return conversationIdTypeC;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v53, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02a3 A[Catch: all -> 0x0544, TryCatch #0 {all -> 0x0544, blocks: (B:144:0x0256, B:146:0x0264, B:149:0x0273, B:151:0x027b, B:153:0x028e, B:156:0x0297, B:159:0x02a3, B:172:0x0301, B:162:0x02b4, B:164:0x02c7, B:166:0x02cf, B:171:0x02f4, B:169:0x02e2, B:173:0x0305), top: B:327:0x0256, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0447 A[Catch: all -> 0x056f, TryCatch #5 {all -> 0x056f, blocks: (B:3:0x000a, B:5:0x002b, B:7:0x0033, B:9:0x0049, B:10:0x004c, B:12:0x0052, B:13:0x0055, B:14:0x0058, B:133:0x0215, B:134:0x0217, B:136:0x0221, B:137:0x0228, B:139:0x023a, B:140:0x023d, B:142:0x0245, B:143:0x024c, B:147:0x026e, B:175:0x0316, B:177:0x0321, B:179:0x0327, B:180:0x032c, B:186:0x0368, B:192:0x0395, B:200:0x03a3, B:199:0x03a0, B:201:0x03a4, B:203:0x03aa, B:204:0x03ad, B:206:0x03b5, B:207:0x03b8, B:211:0x03cb, B:213:0x03d6, B:214:0x03d8, B:216:0x03e3, B:218:0x03ee, B:229:0x0408, B:230:0x040a, B:232:0x0416, B:234:0x0423, B:236:0x042b, B:237:0x042d, B:239:0x0435, B:241:0x043d, B:242:0x043f, B:244:0x0447, B:246:0x044e, B:257:0x0467, B:258:0x0469, B:260:0x0473, B:262:0x047f, B:264:0x0483, B:265:0x0485, B:267:0x048f, B:268:0x0492, B:270:0x0498, B:271:0x049b, B:273:0x04a4, B:274:0x04a6, B:276:0x04b0, B:278:0x04b5, B:280:0x04bc, B:282:0x04c2, B:284:0x04c6, B:285:0x04c8, B:288:0x04d7, B:290:0x04dd, B:291:0x04e0, B:293:0x04eb, B:295:0x04f3, B:296:0x04fc, B:298:0x0510, B:300:0x0518, B:301:0x0525, B:303:0x052b, B:305:0x0533, B:306:0x053c, B:279:0x04b9, B:261:0x047b, B:252:0x045a, B:253:0x045d, B:254:0x0460, B:255:0x0463, B:245:0x044b, B:224:0x03fb, B:225:0x03fe, B:226:0x0401, B:227:0x0404, B:217:0x03eb, B:210:0x03c9, B:315:0x054e, B:314:0x054b, B:16:0x005e, B:17:0x0062, B:18:0x0066, B:19:0x006a, B:20:0x006e, B:21:0x0072, B:22:0x0076, B:23:0x007a, B:24:0x007e, B:25:0x0082, B:26:0x0086, B:27:0x008a, B:28:0x008e, B:29:0x0092, B:30:0x0096, B:31:0x009a, B:32:0x009e, B:33:0x00a2, B:34:0x00a6, B:35:0x00aa, B:36:0x00ae, B:37:0x00b2, B:38:0x00b6, B:39:0x00ba, B:40:0x00be, B:41:0x00c2, B:42:0x00c6, B:43:0x00ca, B:44:0x00ce, B:45:0x00d2, B:46:0x00d6, B:47:0x00da, B:48:0x00de, B:49:0x00e2, B:50:0x00e6, B:51:0x00ea, B:52:0x00ee, B:53:0x00f2, B:54:0x00f6, B:55:0x00fa, B:56:0x00fe, B:57:0x0102, B:58:0x0106, B:59:0x010a, B:60:0x010e, B:61:0x0112, B:62:0x0116, B:63:0x011a, B:64:0x011e, B:65:0x0122, B:66:0x0126, B:67:0x012a, B:68:0x012e, B:69:0x0132, B:70:0x0136, B:71:0x013a, B:72:0x013e, B:73:0x0142, B:74:0x0146, B:75:0x014a, B:76:0x014e, B:77:0x0152, B:78:0x0156, B:79:0x015a, B:80:0x015e, B:81:0x0162, B:82:0x0166, B:83:0x016a, B:84:0x016e, B:85:0x0172, B:86:0x0176, B:87:0x017a, B:88:0x017e, B:89:0x0182, B:90:0x0186, B:91:0x018a, B:92:0x018e, B:93:0x0192, B:94:0x0196, B:95:0x019a, B:96:0x019e, B:97:0x01a2, B:98:0x01a6, B:99:0x01aa, B:100:0x01ae, B:101:0x01b2, B:102:0x01b6, B:103:0x01ba, B:104:0x01be, B:105:0x01c2, B:106:0x01c6, B:107:0x01c9, B:108:0x01cc, B:109:0x01cf, B:110:0x01d2, B:111:0x01d5, B:112:0x01d8, B:113:0x01db, B:114:0x01de, B:115:0x01e1, B:116:0x01e4, B:117:0x01e7, B:118:0x01ea, B:119:0x01ed, B:120:0x01f0, B:121:0x01f3, B:122:0x01f6, B:123:0x01f9, B:124:0x01fc, B:125:0x01ff, B:126:0x0202, B:127:0x0205, B:128:0x0208, B:129:0x020b, B:130:0x020e, B:131:0x0211, B:316:0x054f, B:317:0x055e, B:318:0x055f, B:319:0x056e, B:144:0x0256, B:146:0x0264, B:149:0x0273, B:151:0x027b, B:153:0x028e, B:156:0x0297, B:159:0x02a3, B:172:0x0301, B:162:0x02b4, B:164:0x02c7, B:166:0x02cf, B:171:0x02f4, B:169:0x02e2, B:173:0x0305, B:181:0x0330, B:183:0x0338, B:185:0x035d, B:188:0x036c, B:189:0x0383, B:190:0x0384, B:311:0x0546, B:196:0x039b), top: B:335:0x000a, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Type inference failed for: r10v2, types: [alqm, java.lang.Object] */
    @Override // defpackage.cpsm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MessagesTable.BindData a() {
        eplg eplgVar;
        int i;
        SelfIdentityId selfIdentityIdF;
        String strR;
        eieu eieuVarK = eiiy.k("CmsMessagesFactoryImpl#getMessagesBindData");
        try {
            ejwl.l(!ecem.g());
            eplf eplfVarA = ((cpte) this.d).a();
            epku epkuVarA = ((cptb) this.h).a();
            if (eplfVarA.equals(eplf.a)) {
                throw new cptd(a.v(this.c.c, "Message model missing for cmsObject: "));
            }
            if (epkuVarA.equals(epku.a)) {
                throw new cptc(a.v(this.c.c, "EncryptedFrequentlyChangedMessageFields missing for cmsObject: "));
            }
            String[] strArr = MessagesTable.a;
            bquv bquvVar = new bquv();
            eqnd eqndVar = this.c;
            bquvVar.k(eqndVar.j);
            String str = eqndVar.k;
            if (!TextUtils.isEmpty(str)) {
                bquvVar.i(str);
            }
            int i2 = epkuVarA.b;
            if (i2 != 300) {
                switch (i2) {
                    case 0:
                        eplgVar = eplg.STATUS_UNKNOWN;
                        break;
                    case 1:
                        eplgVar = eplg.OUTGOING_COMPLETE;
                        break;
                    case 2:
                        eplgVar = eplg.OUTGOING_DELIVERED;
                        break;
                    case 3:
                        eplgVar = eplg.OUTGOING_DRAFT;
                        break;
                    case 4:
                        eplgVar = eplg.OUTGOING_YET_TO_SEND;
                        break;
                    case 5:
                        eplgVar = eplg.OUTGOING_SENDING;
                        break;
                    case 6:
                        eplgVar = eplg.OUTGOING_RESENDING;
                        break;
                    case 7:
                        eplgVar = eplg.OUTGOING_AWAITING_RETRY;
                        break;
                    case 8:
                        eplgVar = eplg.OUTGOING_FAILED_GENERIC;
                        break;
                    case 9:
                        eplgVar = eplg.OUTGOING_FAILED_EMERGENCY_NUMBER;
                        break;
                    case 10:
                        eplgVar = eplg.OUTGOING_SEND_AFTER_PROCESSING;
                        break;
                    case 11:
                        eplgVar = eplg.OUTGOING_DISPLAYED;
                        break;
                    case 12:
                        eplgVar = eplg.OUTGOING_CANCELED;
                        break;
                    case 13:
                        eplgVar = eplg.OUTGOING_FAILED_TOO_LARGE;
                        break;
                    case 14:
                        eplgVar = eplg.OUTGOING_NOT_DELIVERED_YET;
                        break;
                    case 15:
                        eplgVar = eplg.OUTGOING_REVOCATION_PENDING;
                        break;
                    case 16:
                        eplgVar = eplg.OUTGOING_SCHEDULED;
                        break;
                    case 17:
                        eplgVar = eplg.OUTGOING_FAILED_RECIPIENT_LOST_RCS;
                        break;
                    case 18:
                        eplgVar = eplg.OUTGOING_FAILED_NO_RETRY_NO_FALLBACK;
                        break;
                    case 19:
                        eplgVar = eplg.OUTGOING_FAILED_RECIPIENT_DID_NOT_DECRYPT;
                        break;
                    case 20:
                        eplgVar = eplg.OUTGOING_VALIDATING;
                        break;
                    case 21:
                        eplgVar = eplg.OUTGOING_FAILED_RECIPIENT_LOST_ENCRYPTION;
                        break;
                    case 22:
                        eplgVar = eplg.OUTGOING_FAILED_RECIPIENT_DID_NOT_DECRYPT_NO_MORE_RETRY;
                        break;
                    case 23:
                        eplgVar = eplg.OUTGOING_DELETED;
                        break;
                    case 24:
                        eplgVar = eplg.OUTGOING_FAILED_RECIPIENT_NEGATIVE_DELIVERY;
                        break;
                    case 25:
                        eplgVar = eplg.MESSAGE_STATUS_OUTGOING_FAILED_EMERGENCY_PROTOCOL_DETERMINATION_MESSAGE;
                        break;
                    default:
                        switch (i2) {
                            case VCardConstants.DEFAULT_PREF /* 100 */:
                                eplgVar = eplg.INCOMING_COMPLETE;
                                break;
                            case EnergyProfile.EVCONNECTOR_TYPE_OTHER /* 101 */:
                                eplgVar = eplg.INCOMING_YET_TO_MANUAL_DOWNLOAD;
                                break;
                            case 102:
                                eplgVar = eplg.INCOMING_RETRYING_MANUAL_DOWNLOAD;
                                break;
                            case 103:
                                eplgVar = eplg.INCOMING_MANUAL_DOWNLOADING;
                                break;
                            case 104:
                                eplgVar = eplg.INCOMING_RETRYING_AUTO_DOWNLOAD;
                                break;
                            case 105:
                                eplgVar = eplg.INCOMING_AUTO_DOWNLOADING;
                                break;
                            case 106:
                                eplgVar = eplg.INCOMING_DOWNLOAD_FAILED;
                                break;
                            case 107:
                                eplgVar = eplg.INCOMING_EXPIRED_OR_NOT_AVAILABLE;
                                break;
                            case 108:
                                eplgVar = eplg.INCOMING_DELIVERED;
                                break;
                            case 109:
                                eplgVar = eplg.INCOMING_DISPLAYED;
                                break;
                            case 110:
                                eplgVar = eplg.INCOMING_DOWNLOAD_CANCELED;
                                break;
                            case 111:
                                eplgVar = eplg.INCOMING_DOWNLOAD_FAILED_TOO_LARGE;
                                break;
                            case 112:
                                eplgVar = eplg.INCOMING_DOWNLOAD_FAILED_SIM_HAS_NO_DATA;
                                break;
                            case 113:
                                eplgVar = eplg.INCOMING_FAILED_TO_DECRYPT;
                                break;
                            case 114:
                                eplgVar = eplg.INCOMING_DECRYPTION_ABORTED;
                                break;
                            case 115:
                                eplgVar = eplg.INCOMING_AWAITING_AUTO_DOWNLOAD;
                                break;
                            case 116:
                                eplgVar = eplg.INCOMING_UNKNOWN_CONTENT_TYPE;
                                break;
                            case 117:
                                eplgVar = eplg.INCOMING_DELETED;
                                break;
                            default:
                                switch (i2) {
                                    case BasePaymentResult.ERROR_REQUEST_FAILED /* 200 */:
                                        eplgVar = eplg.TOMBSTONE_PARTICIPANT_JOINED;
                                        break;
                                    case BasePaymentResult.ERROR_REQUEST_TIMEOUT /* 201 */:
                                        eplgVar = eplg.TOMBSTONE_PARTICIPANT_LEFT;
                                        break;
                                    case BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED /* 202 */:
                                        eplgVar = eplg.TOMBSTONE_SELF_LEFT;
                                        break;
                                    case BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED /* 203 */:
                                        eplgVar = eplg.TOMBSTONE_RCS_GROUP_CREATED;
                                        break;
                                    case 204:
                                        eplgVar = eplg.TOMBSTONE_MMS_GROUP_CREATED;
                                        break;
                                    case 205:
                                        eplgVar = eplg.TOMBSTONE_SMS_BROADCAST_CREATED;
                                        break;
                                    case 206:
                                        eplgVar = eplg.TOMBSTONE_ONE_ON_ONE_SMS_CREATED;
                                        break;
                                    case 207:
                                        eplgVar = eplg.TOMBSTONE_ONE_ON_ONE_RCS_CREATED;
                                        break;
                                    case 208:
                                        eplgVar = eplg.TOMBSTONE_SWITCH_TO_GROUP_MMS;
                                        break;
                                    case 209:
                                        eplgVar = eplg.TOMBSTONE_SWITCH_TO_BROADCAST_SMS;
                                        break;
                                    case 210:
                                        eplgVar = eplg.TOMBSTONE_SHOW_LINK_PREVIEWS;
                                        break;
                                    case 211:
                                        eplgVar = eplg.TOMBSTONE_GROUP_RENAMED_LOCAL;
                                        break;
                                    case 212:
                                        eplgVar = eplg.TOMBSTONE_VERIFIED_SMS_APPLICABLE;
                                        break;
                                    case 213:
                                        eplgVar = eplg.TOMBSTONE_ENCRYPTED_ONE_ON_ONE_RCS_CREATED;
                                        break;
                                    case 214:
                                        eplgVar = eplg.TOMBSTONE_PROTOCOL_SWITCH_TO_TEXT;
                                        break;
                                    case 215:
                                        eplgVar = eplg.TOMBSTONE_PROTOCOL_SWITCH_TO_RCS;
                                        break;
                                    case 216:
                                        eplgVar = eplg.TOMBSTONE_PROTOCOL_SWITCH_TO_ENCRYPTED_RCS;
                                        break;
                                    case 217:
                                        eplgVar = eplg.TOMBSTONE_GROUP_RENAMED_GLOBAL;
                                        break;
                                    case 218:
                                        eplgVar = eplg.TOMBSTONE_GROUP_NAME_CLEARED_GLOBAL;
                                        break;
                                    case 219:
                                        eplgVar = eplg.TOMBSTONE_PROTOCOL_SWITCH_TO_ENCRYPTED_RCS_INFO;
                                        break;
                                    case 220:
                                        eplgVar = eplg.TOMBSTONE_SELF_REMOVED_FROM_GROUP;
                                        break;
                                    case 221:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_PARTICIPANT_REMOVED_FROM_GROUP;
                                        break;
                                    case 222:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SMS_NORM_PARTICIPANT_UPGRADED;
                                        break;
                                    case 223:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_RCS_NORM_PARTICIPANT_UPGRADED;
                                        break;
                                    case 224:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_ENCRYPTED_RCS_NORM_PARTICIPANT_UPGRADED;
                                        break;
                                    case 225:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_ENCRYPTED_GROUP_PARTICIPANT_JOINED;
                                        break;
                                    case 226:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_ENCRYPTED_GROUP_PARTICIPANT_JOINED_INFO;
                                        break;
                                    case 227:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_ENCRYPTED_GROUP_PARTICIPANT_LEFT;
                                        break;
                                    case 228:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_ENCRYPTED_GROUP_SELF_LEFT;
                                        break;
                                    case 229:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_ENCRYPTED_GROUP_CREATED;
                                        break;
                                    case 230:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SELF_REMOVED_FROM_ENCRYPTED_GROUP;
                                        break;
                                    case 231:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_PARTICIPANT_REMOVED_FROM_ENCRYPTED_GROUP;
                                        break;
                                    case 232:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SUGGESTION_SHORTCUT_STAR_TOOLSTONE;
                                        break;
                                    case 233:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_GROUP_PROTOCOL_SWITCH_RCS_TO_E2EE;
                                        break;
                                    case 234:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_GROUP_PROTOCOL_SWITCH_E2EE_TO_RCS;
                                        break;
                                    case 235:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_PROTOCOL_SWITCH_TEXT_TO_E2EE;
                                        break;
                                    case 236:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_PROTOCOL_SWITCH_E2EE_TO_TEXT;
                                        break;
                                    case 237:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_PROTOCOL_SWITCH_RCS_TO_E2EE;
                                        break;
                                    case 238:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_PROTOCOL_SWITCH_E2EE_TO_RCS;
                                        break;
                                    case 239:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SATELLITE_EDUCATION;
                                        break;
                                    case 240:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_RBM_SIM_SWITCH;
                                        break;
                                    case 241:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_RBM_PRIVACY_NOTICE;
                                        break;
                                    case 242:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_PENPAL_CONVERSATION_NOTICE;
                                        break;
                                    case 243:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_MEET_OTHER_PARTICIPANT_REACHABLE;
                                        break;
                                    case 244:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_MISSED_VIDEO_CALL;
                                        break;
                                    case 245:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_PARTICIPANT_THEME_CHANGE;
                                        break;
                                    case 246:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SATELLITE_END_OF_EMERGENCY_SUCCESS_HELP_STILL_NEEDED;
                                        break;
                                    case 247:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SATELLITE_END_OF_EMERGENCY_SUCCESS_HELP_NO_LONGER_NEEDED;
                                        break;
                                    case 248:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SATELLITE_END_OF_EMERGENCY_FAILURE_HELP_STILL_NEEDED;
                                        break;
                                    case 249:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SATELLITE_END_OF_EMERGENCY_FAILURE_HELP_NO_LONGER_NEEDED;
                                        break;
                                    case 250:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SATELLITE_END_OF_EMERGENCY_UNEXPECTED_END;
                                        break;
                                    case 251:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SATELLITE_MESSAGING_TOOLSTONE;
                                        break;
                                    case 252:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_GROUP_PROTOCOL_SWITCH_E2EE_TO_MMS;
                                        break;
                                    case 253:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_PENPAL_PROACTIVE_MESSAGE_NOTICE;
                                        break;
                                    case 254:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SUGGESTION_POSSIBLE_SCAM_TOOLSTONE;
                                        break;
                                    case 255:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_CHATBOT_UNSUBSCRIBE_SENT;
                                        break;
                                    case 256:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_CHATBOT_SUBSCRIBE_SENT;
                                        break;
                                    case 257:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_CHATBOT_UNSUBSCRIBE_CONFIRMED;
                                        break;
                                    case 258:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_CHATBOT_SUBSCRIBE_CONFIRMED;
                                        break;
                                    case 259:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_ACTIVE_SELF_IDENTITY_CHANGED;
                                        break;
                                    case 260:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_GROUP_ICON_CHANGED_GLOBAL;
                                        break;
                                    case 261:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_GROUP_ICON_CLEARED_GLOBAL;
                                        break;
                                    case 262:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_CHATBOT_UNSUBSCRIBE_ERROR;
                                        break;
                                    case 263:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_CHATBOT_SUBSCRIBE_ERROR;
                                        break;
                                    case 264:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_EMERGENCY_CONVERSATION_CREATED;
                                        break;
                                    case 265:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_SENSITIVE_CONTENT_WARNING_TOOLSTONE;
                                        break;
                                    case 266:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_CHATBOT_UNSUBSCRIBE_CONFIRMED_NO_LINK;
                                        break;
                                    case 267:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_CHATBOT_SUBSCRIBE_CONFIRMED_NO_LINK;
                                        break;
                                    case 268:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_EMERGENCY_QUESTIONNAIRE;
                                        break;
                                    case 269:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_CHATBOT_UNSUBSCRIBE_SENT_NO_LINK;
                                        break;
                                    case 270:
                                        eplgVar = eplg.MESSAGE_STATUS_TOMBSTONE_CHATBOT_SUBSCRIBE_SENT_NO_LINK;
                                        break;
                                    default:
                                        eplgVar = null;
                                        break;
                                }
                        }
                }
            } else {
                eplgVar = eplg.DELETED;
            }
            if (eplgVar == null) {
                eplgVar = eplg.UNRECOGNIZED;
            }
            Integer num = (Integer) cptt.a.get(eplgVar);
            if (num != null) {
                bquvVar.aq(num.intValue());
            }
            bquvVar.Z(epkuVarA.d);
            bquvVar.H(epkuVarA.c);
            String str2 = eplfVarA.d;
            if (!TextUtils.isEmpty(str2)) {
                bquvVar.j(str2);
            }
            String str3 = eqndVar.m;
            if (!str3.isEmpty()) {
                bquvVar.m(g(str3));
            }
            final String str4 = eplfVarA.e;
            String str5 = eplfVarA.f;
            eieu eieuVarK2 = eiiy.k("CmsMessagesFactoryImpl#getBugleSelfParticipantId");
            try {
                bbdl bbdlVar = this.j;
                List listH = bbdlVar.h();
                int i3 = ((ekoe) listH).c;
                if (i3 == 1) {
                    selfIdentityIdF = ((axcy) listH.get(0)).f();
                } else {
                    String str6 = this.k;
                    if (str6.isEmpty()) {
                        cczv cczvVar = alvx.a;
                        if (((Boolean) new alvn().get()).booleanValue() && this.l.isPresent()) {
                            for (i = 0; i < i3; i++) {
                                axcy axcyVar = (axcy) listH.get(i);
                                if (!axcyVar.b().isEmpty()) {
                                    cczv cczvVar2 = alvx.a;
                                    if (((Boolean) new alvn().get()).booleanValue()) {
                                        Optional optional = this.l;
                                        if (optional.isPresent() && axcyVar.b().get().equals(optional.get())) {
                                            this.m.c("Bugle.Cms.MatchFiSim.Success.Count");
                                            selfIdentityIdF = axcyVar.f();
                                        }
                                    } else if (axcyVar.b().get().o().equals(str6)) {
                                        this.m.c("Bugle.Cms.MatchFiSim.Success.Count");
                                        selfIdentityIdF = axcyVar.f();
                                    }
                                }
                            }
                            this.m.c("Bugle.Cms.MatchFiSim.Failure.Count");
                            selfIdentityIdF = bbdlVar.d().f();
                        } else {
                            selfIdentityIdF = bbdlVar.d().f();
                        }
                    } else {
                        while (i < i3) {
                        }
                        this.m.c("Bugle.Cms.MatchFiSim.Failure.Count");
                        selfIdentityIdF = bbdlVar.d().f();
                    }
                }
                eieuVarK2.close();
                String str7 = ((SelfIdentityIdImpl) selfIdentityIdF).a;
                if (!TextUtils.isEmpty(str4)) {
                    if (str4.equals(str5)) {
                        bquvVar.ai(str7);
                    } else {
                        eieuVarK2 = eiiy.k("CmsMessagesFactoryImpl#getBugleParticipantId");
                        try {
                            if (this.p.a()) {
                                bsbo bsboVarE = ParticipantsTable.e();
                                bsboVarE.A("CmsMessagesFactoryImpl#getBugleParticipantId");
                                bsboVarE.h(new Function() { // from class: cpss
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        bsbx bsbxVar = (bsbx) obj;
                                        bsbxVar.d(str4);
                                        return bsbxVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                bsboVarE.f(new Function() { // from class: cpst
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        return ((brzh) obj).a;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                ekgb ekgbVarZ = bsboVarE.b().z();
                                if (ekgbVarZ.size() != 1) {
                                    throw new cptf(String.format("Unable to get Participant data for participant_cms_id: %s, object_cms_id: %s", str4, this.c.c));
                                }
                                strR = ((ParticipantsTable.BindData) ekgbVarZ.get(0)).R();
                            } else {
                                strR = (String) ParticipantsTable.j(str4, new Function() { // from class: cpsu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        return ((ParticipantsTable.BindData) obj).R();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }, new Supplier() { // from class: cpsv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        throw new cptf(String.format("Unable to get Participant data for participant_cms_id: %s, object_cms_id: %s", str4, this.a.c.c));
                                    }
                                });
                            }
                            eieuVarK2.close();
                            bquvVar.ai(strR);
                        } finally {
                        }
                    }
                }
                if (!TextUtils.isEmpty(str7)) {
                    bquvVar.ag(str7);
                }
                String str8 = eplfVarA.g;
                if (!TextUtils.isEmpty(str8)) {
                    bquvVar.C(str8);
                }
                bquvVar.aa(eplfVarA.h);
                bquvVar.ak(0L);
                long j = eplfVarA.i;
                if (j == 0) {
                    j = eplfVarA.h;
                }
                bquvVar.ak(j);
                eplh eplhVarB = eplh.b(eplfVarA.j);
                if (eplhVarB == null) {
                    eplhVarB = eplh.UNRECOGNIZED;
                }
                Integer num2 = (Integer) cptt.b.get(eplhVarB);
                if (num2 != null) {
                    bquvVar.P(num2.intValue());
                } else {
                    bquvVar.P(-1);
                }
                int i4 = eplfVarA.k;
                epll epllVar = i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? null : epll.PRIORITY_LOW : epll.PRIORITY_NORMAL : epll.PRIORITY_HIGH : epll.PRIORITY_UNKNOWN;
                if (epllVar == null) {
                    epllVar = epll.UNRECOGNIZED;
                }
                Integer num3 = (Integer) cptt.f.get(epllVar);
                if (num3 != null) {
                    bquvVar.ap(num3.intValue());
                    if (num3.intValue() == 0) {
                        eplh eplhVarB2 = eplh.b(eplfVarA.j);
                        if (eplhVarB2 == null) {
                            eplhVarB2 = eplh.UNRECOGNIZED;
                        }
                        if (eplhVarB2.equals(eplh.MMS)) {
                            bquvVar.ap(128);
                        } else {
                            eplh eplhVarB3 = eplh.b(eplfVarA.j);
                            if (eplhVarB3 == null) {
                                eplhVarB3 = eplh.UNRECOGNIZED;
                            }
                            if (eplhVarB3.equals(eplh.RCS)) {
                            }
                        }
                    }
                } else {
                    bquvVar.ap(128);
                }
                int i5 = eplfVarA.l;
                epkx epkxVar = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? null : epkx.CAN_FALLBACK : epkx.ENCRYPTED : epkx.UNENCRYPTED : epkx.ETOUFFEE_STATUS_UNKNOWN;
                if (epkxVar == null) {
                    epkxVar = epkx.UNRECOGNIZED;
                }
                Integer num4 = (Integer) cptt.g.get(epkxVar);
                if (num4 != null) {
                    bquvVar.T(num4.intValue());
                } else {
                    bquvVar.T(0);
                }
                epkp epkpVar = eplfVarA.m;
                if (epkpVar == null) {
                    epkpVar = epkp.a;
                }
                String str9 = epkpVar.b;
                String str10 = epkpVar.c;
                if (!TextUtils.isEmpty(str9)) {
                    bquvVar.h(str9);
                }
                if (!TextUtils.isEmpty(str10)) {
                    bquvVar.n(str10);
                }
                bquvVar.l(cpyi.CMS_RESTORE_IN_PROGRESS);
                epkw epkwVar = eplfVarA.n;
                if (epkwVar == null) {
                    epkwVar = epkw.a;
                }
                int i6 = epkwVar.b;
                String str11 = epkwVar.c;
                if (!TextUtils.isEmpty(str11)) {
                    bquvVar.am(str11);
                }
                if (i6 != 0) {
                    bquvVar.al(i6);
                } else {
                    bquvVar.al(-1);
                }
                if ((eplfVarA.b & 8) != 0) {
                    eplp eplpVar = eplfVarA.s;
                    if (eplpVar == null) {
                        eplpVar = eplp.a;
                    }
                    bquvVar.D(eplpVar.b);
                    String str12 = eplpVar.c;
                    if (!TextUtils.isEmpty(str12) && num2 != null && num2.intValue() == 2) {
                        bquvVar.z(str12);
                    }
                }
                bquvVar.w(eplfVarA.u);
                if ((eplfVarA.b & 32) != 0 && !eplfVarA.v.isEmpty()) {
                    bquvVar.W(basd.a(eplfVarA.v));
                }
                if (((Boolean) ((cczi) cpyl.V.get()).e()).booleanValue() && !eplfVarA.x.isEmpty()) {
                    bquvVar.x(Optional.of(UUID.fromString(eplfVarA.x)));
                }
                if ((eplfVarA.b & 64) != 0 && !eplfVarA.w.isEmpty()) {
                    bquvVar.L(basd.a(eplfVarA.w));
                }
                MessagesTable.BindData bindDataA = bquvVar.a();
                eieuVarK.close();
                return bindDataA;
            } finally {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpsm
    public final epjf b() {
        epjf epjfVar;
        eieu eieuVarK = eiiy.k("CmsMessagesFactoryImpl#getAdditionalFields");
        try {
            if (this.n.a() && cpyl.a()) {
                ejwl.l(!ecem.g());
                epjfVar = (epjf) this.i.get();
            } else {
                epjfVar = epjf.a;
            }
            eieuVarK.close();
            return epjfVar;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpsm
    public final List c() {
        epkn epknVar;
        eieu eieuVarK = eiiy.k("CmsMessagesFactoryImpl#getMessagePartsList");
        try {
            ejwl.l(!ecem.g());
            int i = ekgb.d;
            ekfw ekfwVar = new ekfw();
            for (eplj epljVar : ((cpte) this.d).a().p) {
                String str = this.c.m;
                eieu eieuVarK2 = eiiy.k("CmsMessagesFactoryImpl#restorePartsForMessagePartModel");
                try {
                    String[] strArr = PartsTable.a;
                    bscm bscmVar = new bscm();
                    if (!str.isEmpty()) {
                        bscmVar.u(g(str));
                    }
                    eplk eplkVarB = eplk.b(epljVar.e);
                    if (eplkVarB == null) {
                        eplkVarB = eplk.UNRECOGNIZED;
                    }
                    switch (eplkVarB.ordinal()) {
                        case 1:
                            eplr eplrVar = epljVar.b == 3 ? (eplr) epljVar.c : eplr.a;
                            bscmVar.Z(eplrVar.c);
                            bscmVar.t("text/plain");
                            epkz epkzVar = eplrVar.d;
                            if (epkzVar == null) {
                                epkzVar = epkz.a;
                            }
                            epkz epkzVar2 = epkz.a;
                            if (epkzVar.equals(epkzVar2)) {
                                this.g = Optional.empty();
                                break;
                            } else {
                                epkz epkzVar3 = eplrVar.d;
                                if (epkzVar3 != null) {
                                    epkzVar2 = epkzVar3;
                                }
                                this.g = Optional.of(e(epkzVar2));
                                break;
                            }
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                            epkm epkmVar = epljVar.b == 4 ? (epkm) epljVar.c : epkm.a;
                            bscmVar.n(epkmVar.d);
                            bscmVar.l(epkmVar.g);
                            bscmVar.y(epkmVar.h);
                            bscmVar.v(epkmVar.m);
                            bscmVar.ae((int) epkmVar.l);
                            bscmVar.A((int) epkmVar.k);
                            bscmVar.Y(epkmVar.e);
                            bscmVar.o(epkmVar.b.I());
                            bscmVar.m(epkmVar.c.I());
                            bscmVar.k(bvdl.CMS_MEDIA_DOWNLOAD_NOT_STARTED);
                            switch (epkmVar.f) {
                                case 0:
                                    epknVar = epkn.ATTACHMENT_TYPE_UNKNOWN;
                                    break;
                                case 1:
                                    epknVar = epkn.IMAGE_JPEG;
                                    break;
                                case 2:
                                    epknVar = epkn.IMAGE_JPG;
                                    break;
                                case 3:
                                    epknVar = epkn.IMAGE_PNG;
                                    break;
                                case 4:
                                    epknVar = epkn.IMAGE_GIF;
                                    break;
                                case 5:
                                    epknVar = epkn.IMAGE_WEBP;
                                    break;
                                case 6:
                                    epknVar = epkn.IMAGE_HEIF;
                                    break;
                                case 7:
                                    epknVar = epkn.IMAGE_WBMP;
                                    break;
                                case 8:
                                    epknVar = epkn.IMAGE_X_MS_BMP;
                                    break;
                                case 9:
                                    epknVar = epkn.VIDEO_MP4;
                                    break;
                                case 10:
                                    epknVar = epkn.VIDEO_3G2;
                                    break;
                                case 11:
                                    epknVar = epkn.VIDEO_3GPP;
                                    break;
                                case 12:
                                    epknVar = epkn.VIDEO_WEBM;
                                    break;
                                case 13:
                                    epknVar = epkn.VIDEO_MKV;
                                    break;
                                case 14:
                                    epknVar = epkn.AUDIO_AAC;
                                    break;
                                case 15:
                                    epknVar = epkn.AUDIO_AMR;
                                    break;
                                case 16:
                                    epknVar = epkn.AUDIO_MP3;
                                    break;
                                case 17:
                                    epknVar = epkn.AUDIO_MPEG;
                                    break;
                                case 18:
                                    epknVar = epkn.AUDIO_MPG;
                                    break;
                                case 19:
                                    epknVar = epkn.AUDIO_MP4;
                                    break;
                                case 20:
                                    epknVar = epkn.AUDIO_MP4_LATM;
                                    break;
                                case 21:
                                    epknVar = epkn.AUDIO_3GPP;
                                    break;
                                case 22:
                                    epknVar = epkn.AUDIO_OGG;
                                    break;
                                case 23:
                                    epknVar = epkn.TEXT_VCARD;
                                    break;
                                case 24:
                                    epknVar = epkn.VIDEO_M4V;
                                    break;
                                case 25:
                                    epknVar = epkn.VIDEO_MPEG4;
                                    break;
                                case 26:
                                    epknVar = epkn.VIDEO_MPEG;
                                    break;
                                case 27:
                                    epknVar = epkn.VIDEO_3GP;
                                    break;
                                case 28:
                                    epknVar = epkn.APP_PDF;
                                    break;
                                case 29:
                                    epknVar = epkn.APP_TXT;
                                    break;
                                case 30:
                                    epknVar = epkn.APP_HTML;
                                    break;
                                case 31:
                                    epknVar = epkn.AUDIO_OGG2;
                                    break;
                                case 32:
                                    epknVar = epkn.APP_SMIL;
                                    break;
                                case 33:
                                    epknVar = epkn.IMAGE_HEIC;
                                    break;
                                case 34:
                                    epknVar = epkn.TEXT_VCARD_RECEIVE;
                                    break;
                                case 35:
                                    epknVar = epkn.VIDEO_HEVC;
                                    break;
                                default:
                                    epknVar = null;
                                    break;
                            }
                            if (epknVar == null) {
                                epknVar = epkn.UNRECOGNIZED;
                            }
                            String str2 = (String) cptt.h.get(epknVar);
                            if (str2 != null) {
                                bscmVar.t(str2);
                                break;
                            }
                            break;
                        case 6:
                        case 8:
                            eplb eplbVar = epljVar.b == 5 ? (eplb) epljVar.c : eplb.a;
                            eplk eplkVarB2 = eplk.b(epljVar.e);
                            if (eplkVarB2 == null) {
                                eplkVarB2 = eplk.UNRECOGNIZED;
                            }
                            boolean zA = this.o.a();
                            bscmVar.D(eplbVar.b);
                            bscmVar.F(eplbVar.c);
                            bscmVar.Z(eplbVar.d);
                            if (zA && eplkVarB2.equals(eplk.RCS_LOCATION)) {
                                bscmVar.t("application/vnd.gsma.rcspushlocation+xml");
                                break;
                            }
                            break;
                    }
                    PartsTable.BindData bindDataA = bscmVar.a();
                    eieuVarK2.close();
                    ekfwVar.h(bindDataA);
                } finally {
                }
            }
            ekgb ekgbVarG = ekfwVar.g();
            eieuVarK.close();
            return ekgbVarG;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpsm
    public final boolean d() {
        return this.f;
    }
}
