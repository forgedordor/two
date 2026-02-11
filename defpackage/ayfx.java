package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.MessagePartData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.ims.rcsservice.chatsession.message.GeneralPurposeRichCard;
import com.google.android.ims.rcsservice.chatsession.message.GeneralPurposeRichCardMediaInfo;
import com.google.android.ims.rcsservice.chatsession.message.RichCardContainer;
import com.google.android.ims.rcsservice.chatsession.message.RichCardParser;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayfx {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/RichCardMessagePartsCreator");
    public final bxoz b;
    private final fcsu c;
    private final dqsn d;
    private final bahv e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ayfx(bxoz bxozVar, dqsn dqsnVar, bahv bahvVar, fcsu fcsuVar) {
        this.b = bxozVar;
        this.d = dqsnVar;
        this.e = bahvVar;
        this.c = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ayfw b(MessageCoreData messageCoreData, GeneralPurposeRichCardMediaInfo generalPurposeRichCardMediaInfo, int i, boolean z) {
        String str;
        bvdy bvdyVar;
        bvdy bvdyVar2;
        bvdy bvdyVar3;
        ayfw ayfwVar = null;
        if (generalPurposeRichCardMediaInfo != null && (str = generalPurposeRichCardMediaInfo.mediaUrl) != null) {
            if (!cqmz.w(str)) {
                ((ekrd) ((ekrd) a.j()).h("com/google/android/apps/messaging/shared/datamodel/action/RichCardMessagePartsCreator", "addRichCardMediaParts", 158, "RichCardMessagePartsCreator.java")).t("Can't add rich card media part to message: the provided media url is not valid: %s", str);
                return null;
            }
            ayfwVar = new ayfw();
            String str2 = generalPurposeRichCardMediaInfo.mediaContentType;
            Long l = generalPurposeRichCardMediaInfo.mediaFileSize;
            long jLongValue = l.longValue();
            if (z) {
                cqmi cqmiVarA = ((cqmj) this.c.b()).a(jLongValue);
                if (cqmiVarA.c()) {
                    bvdyVar = bvdy.NONE;
                } else {
                    ekrd ekrdVar = (ekrd) a.h();
                    ekrdVar.X(new ekrz("mediaSize", Long.class, false, false), l);
                    cqme cqmeVar = (cqme) cqmiVarA;
                    ekrdVar.X(new ekrz("maxAutoDownloadSize", Long.class, false, false), Long.valueOf(cqmeVar.a));
                    ekrdVar.X(new ekrz("reason", String.class, false, false), (String) cqmeVar.b.orElse("<unspecified>"));
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/RichCardMessagePartsCreator", "getRichCardMediaDownloadFailureReason", 230, "RichCardMessagePartsCreator.java")).q("Can not auto download Rich Card media");
                    bvdyVar = bvdy.AUTODOWNLOAD_MAX_FILE_SIZE_EXCEEDED;
                }
            } else {
                bvdyVar = bvdy.REQUIRE_MANUAL_DOWNLOAD;
            }
            bvdy bvdyVar4 = bvdyVar;
            bahv bahvVar = this.e;
            MessagePartData messagePartDataG = bahvVar.g(str2, Uri.parse(str), i, l, elha.RICH_CARD_MEDIA, bvdyVar4);
            messageCoreData.aM(messagePartDataG);
            bvdy bvdyVar5 = bvdy.NONE;
            if (bvdyVar4.equals(bvdyVar5)) {
                ayfwVar.a.add(messagePartDataG);
            }
            String str3 = generalPurposeRichCardMediaInfo.thumbnailUrl;
            if (str3 != null) {
                if (!cqmz.w(str3)) {
                    ((ekrd) ((ekrd) a.j()).h("com/google/android/apps/messaging/shared/datamodel/action/RichCardMessagePartsCreator", "addRichCardMediaParts", 188, "RichCardMessagePartsCreator.java")).t("Can't add rich card media part to message: the provided thumbnail url is not valid: %s", str3);
                    return ayfwVar;
                }
                String str4 = generalPurposeRichCardMediaInfo.thumbnailContentType;
                Long l2 = generalPurposeRichCardMediaInfo.thumbnailFileSize;
                long jLongValue2 = l2.longValue();
                if (z) {
                    long jIntValue = ((Integer) dfaq.E().k().a()).intValue();
                    if (jLongValue2 > jIntValue) {
                        ekrd ekrdVar2 = (ekrd) a.h();
                        ekrdVar2.X(new ekrz("thumbnailSize", Long.class, false, false), l2);
                        ekrdVar2.X(new ekrz("maximumAllowedSize", Long.class, false, false), Long.valueOf(jIntValue));
                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/action/RichCardMessagePartsCreator", "getRichCardThumbnailDownloadFailureReason", 250, "RichCardMessagePartsCreator.java")).q("Rich Card discarded due to oversized media thumbnail.");
                        bvdyVar3 = bvdy.AUTODOWNLOAD_MAX_FILE_SIZE_EXCEEDED;
                    } else {
                        bvdyVar2 = bvdyVar5;
                        MessagePartData messagePartDataG2 = bahvVar.g(str4, Uri.parse(str3), i, l2, elha.RICH_CARD_THUMBNAIL, bvdyVar2);
                        messageCoreData.aM(messagePartDataG2);
                        if (bvdyVar2.equals(bvdyVar5)) {
                            ayfwVar.a.add(messagePartDataG2);
                        }
                    }
                } else {
                    bvdyVar3 = bvdy.REQUIRE_MANUAL_DOWNLOAD;
                }
                bvdyVar2 = bvdyVar3;
                MessagePartData messagePartDataG22 = bahvVar.g(str4, Uri.parse(str3), i, l2, elha.RICH_CARD_THUMBNAIL, bvdyVar2);
                messageCoreData.aM(messagePartDataG22);
                if (bvdyVar2.equals(bvdyVar5)) {
                }
            }
        }
        return ayfwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, MessageCoreData messageCoreData, boolean z) {
        int i = 0;
        RichCardContainer richCardContainer = new RichCardParser(str, false).parse(true);
        if (richCardContainer == null) {
            ekrd ekrdVar = (ekrd) a.j();
            ekrdVar.X(new ekrz("json", String.class, false, false), cqcv.b(str));
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/RichCardMessagePartsCreator", "addRichCardParts", 84, "RichCardMessagePartsCreator.java")).q("Rich Card parser failed to parse the incoming raw data.");
            return;
        }
        if (!TextUtils.isEmpty(richCardContainer.getExtractedTitle())) {
            messageCoreData.aM(this.e.i(richCardContainer.getExtractedTitle()));
        }
        if (!TextUtils.isEmpty(richCardContainer.getExtractedDescription())) {
            messageCoreData.aM(this.e.i(richCardContainer.getExtractedDescription()));
        }
        final ayfw ayfwVar = new ayfw();
        if (richCardContainer.containsStandaloneCard()) {
            messageCoreData.aM(this.e.h(str, elha.RICH_CARD));
            ayfw ayfwVarB = b(messageCoreData, richCardContainer.getStandaloneCard().content.media, 0, z);
            if (ayfwVarB != null) {
                ayfwVar.a(ayfwVarB);
            }
        } else if (richCardContainer.containsCarousel()) {
            messageCoreData.aM(this.e.h(str, elha.RICH_CARD_CAROUSEL));
            Iterator<GeneralPurposeRichCard> it = richCardContainer.getGeneralPurposeCards().iterator();
            while (it.hasNext()) {
                int i2 = i + 1;
                ayfw ayfwVarB2 = b(messageCoreData, it.next().content.media, i, z);
                if (ayfwVarB2 != null) {
                    ayfwVar.a(ayfwVarB2);
                }
                i = i2;
            }
        }
        if (z) {
            this.d.g(new dqsm() { // from class: ayfu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.dqsm
                public final eieu a() {
                    return eiiy.k("RCMPC::downloadRichCardMediaParts::runAfterCommit");
                }
            }, null, new Runnable() { // from class: ayfv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    ayfv ayfvVar = this;
                    List<MessagePartCoreData> list = ayfwVar.a;
                    for (MessagePartCoreData messagePartCoreData : list) {
                        ayfx ayfxVar = ayfvVar.a;
                        if (messagePartCoreData.K() == elha.RICH_CARD_THUMBNAIL) {
                            Integer num = (Integer) dfaq.E().k().a();
                            num.intValue();
                            Uri uriV = messagePartCoreData.v();
                            uriV.getClass();
                            ekrd ekrdVar2 = (ekrd) ayfx.a.h();
                            ekrdVar2.X(new ekrz("downloadUrl", String.class, false, false), uriV.toString());
                            ekrdVar2.X(new ekrz("expectedSize", Long.class, false, false), Long.valueOf(messagePartCoreData.p()));
                            ekrdVar2.X(new ekrz("maxThumbnailSize", Integer.class, false, false), num);
                            ekrdVar2.X(new ekrz("conversationId", String.class, false, false), messagePartCoreData.A().a());
                            ekrdVar2.X(new ekrz("messageId", String.class, false, false), messagePartCoreData.B().b());
                            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/action/RichCardMessagePartsCreator", "downloadRichCardThumbnail", 301, "RichCardMessagePartsCreator.java")).q("Requesting thumbnail download");
                            bxoz bxozVar = ayfxVar.b;
                            if (bxozVar != null) {
                                bxozVar.a(messagePartCoreData, new bxqj[0]);
                            }
                        } else if (messagePartCoreData.K() == elha.RICH_CARD_MEDIA) {
                            Uri uriV2 = messagePartCoreData.v();
                            uriV2.getClass();
                            ekrd ekrdVar3 = (ekrd) ayfx.a.h();
                            ekrdVar3.X(new ekrz("downloadUrl", String.class, false, false), uriV2.toString());
                            ekrdVar3.X(new ekrz("expectedSize", Long.class, false, false), Long.valueOf(messagePartCoreData.p()));
                            ekrdVar3.X(new ekrz("conversationId", String.class, false, false), messagePartCoreData.A().a());
                            ekrdVar3.X(new ekrz("messageId", String.class, false, false), messagePartCoreData.B().b());
                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/datamodel/action/RichCardMessagePartsCreator", "downloadRichCardMedia", 323, "RichCardMessagePartsCreator.java")).q("Requesting media download");
                            bxoz bxozVar2 = ayfxVar.b;
                            if (bxozVar2 != null) {
                                bxozVar2.a(messagePartCoreData, new bxqj[0]);
                            }
                        }
                        ayfvVar = this;
                    }
                    list.clear();
                }
            });
        }
    }
}
