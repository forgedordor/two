package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.util.Objects;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvsl {
    public static final cqce a = cqce.g("BugleDataModel", "AttachmentToBlobstoreUploader");
    public static final cczv b = cdag.q(164486593, "enable_attachment_to_blobstore_uploader");
    public final fcsu c;
    public final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final eosc g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvsl(fcsu fcsuVar, fcsu fcsuVar2, eosc eoscVar, fcsu fcsuVar3, fcsu fcsuVar4) {
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.c = fcsuVar3;
        this.g = eoscVar;
        this.d = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ArrayList b(List list, String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                for (MessagePartCoreData messagePartCoreData : ((bazb) it.next()).M()) {
                    if (f(messagePartCoreData)) {
                        arrayList.add(messagePartCoreData);
                    }
                }
            }
        } else {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((bazb) it2.next()).M().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        MessagePartCoreData messagePartCoreData2 = (MessagePartCoreData) it3.next();
                        if (TextUtils.equals(messagePartCoreData2.W(), str) && f(messagePartCoreData2)) {
                            arrayList.add(messagePartCoreData2);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean d(MessagePartCoreData messagePartCoreData) {
        return (TextUtils.isEmpty(messagePartCoreData.N()) || messagePartCoreData.ba()) && !messagePartCoreData.aT();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean e(MessagePartCoreData messagePartCoreData) {
        return (TextUtils.isEmpty(messagePartCoreData.Q()) || messagePartCoreData.bb()) && !messagePartCoreData.aU();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean f(MessagePartCoreData messagePartCoreData) {
        if (messagePartCoreData.t() == null) {
            return false;
        }
        if (d(messagePartCoreData)) {
            return true;
        }
        return messagePartCoreData.bj() && e(messagePartCoreData);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju a(List list, boolean z, String str, cedp cedpVar, Optional optional) {
        eiju eijuVarG;
        final eiju eijuVarG2;
        final eiju eijuVarG3;
        if (list.isEmpty() || ((Optional) this.e.b()).isEmpty()) {
            return eijx.e(null);
        }
        int iIntValue = ((Integer) bvfd.m.e()).intValue();
        cqce cqceVar = a;
        cqbd cqbdVarC = cqceVar.c();
        cqbdVarC.I("started for");
        cqbdVarC.L("parts", list);
        cqbdVarC.r();
        final ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MessagePartCoreData messagePartCoreData = (MessagePartCoreData) it.next();
            if (messagePartCoreData.bj()) {
                if (TextUtils.isEmpty(str) || !TextUtils.equals(messagePartCoreData.W(), str)) {
                    fcsu fcsuVar = this.f;
                    if (!((cehg) fcsuVar.b()).F()) {
                        if (e(messagePartCoreData)) {
                            i++;
                            cqbd cqbdVarA = cqceVar.a();
                            cqbdVarA.I("Uploading attachments (missing compressedBlobId)");
                            cqbdVarA.A("partId", messagePartCoreData.W());
                            cqbdVarA.r();
                            eijuVarG = eiju.g(((cehg) fcsuVar.b()).i(messagePartCoreData, cedpVar, optional));
                        } else {
                            eijuVarG = null;
                        }
                        if (!z && d(messagePartCoreData) && ((cehg) fcsuVar.b()).G(messagePartCoreData)) {
                            cqbd cqbdVarA2 = cqceVar.a();
                            cqbdVarA2.I("Uploading attachments (missing blobId)");
                            cqbdVarA2.A("partId", messagePartCoreData.W());
                            cqbdVarA2.r();
                            i++;
                            eijuVarG3 = eiju.g(((cehg) fcsuVar.b()).h(messagePartCoreData, cedpVar, optional));
                            eijuVarG2 = eijuVarG;
                        } else {
                            eijuVarG2 = eijuVarG;
                            eijuVarG3 = null;
                        }
                        if (eijuVarG2 != null) {
                            if (eijuVarG2 == null) {
                            }
                        }
                    } else if (d(messagePartCoreData) && e(messagePartCoreData)) {
                        i++;
                        cqbd cqbdVarA3 = cqceVar.a();
                        cqbdVarA3.I("Uploading attachments (missing both blobIds)");
                        cqbdVarA3.A("partId", messagePartCoreData.W());
                        cqbdVarA3.r();
                        eijuVarG2 = eiju.g(((cehg) fcsuVar.b()).i(messagePartCoreData, cedpVar, optional));
                        eijuVarG3 = null;
                        if (eijuVarG2 != null && eijuVarG3 != null) {
                            arrayList.add(eijx.k(eijuVarG2, eijuVarG3).a(new Callable() { // from class: bvsj
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    cqce cqceVar2 = bvsl.a;
                                    MessagePartCoreData messagePartCoreData2 = (MessagePartCoreData) eork.q(eijuVarG2);
                                    MessagePartCoreData messagePartCoreData3 = (MessagePartCoreData) eork.q(eijuVarG3);
                                    if (!Objects.equals(messagePartCoreData3, messagePartCoreData2)) {
                                        String strQ = messagePartCoreData2.Q();
                                        if (strQ != null) {
                                            messagePartCoreData3.an(strQ);
                                        }
                                        messagePartCoreData3.ap(messagePartCoreData2.bE());
                                    }
                                    return messagePartCoreData3;
                                }
                            }, this.g));
                        } else if (eijuVarG2 == null) {
                            arrayList.add(eijuVarG2);
                        } else if (eijuVarG3 != null) {
                            arrayList.add(eijuVarG3);
                        }
                    } else {
                        eijuVarG3 = null;
                    }
                } else {
                    i++;
                    cqbd cqbdVarA4 = cqceVar.a();
                    cqbdVarA4.I("Uploading attachments (just full-size)");
                    cqbdVarA4.A("partId", messagePartCoreData.W());
                    cqbdVarA4.r();
                    eijuVarG3 = eiju.g(((cehg) this.f.b()).h(messagePartCoreData, cedpVar, optional));
                }
                eijuVarG2 = null;
                if (eijuVarG2 != null) {
                }
            } else if (!z || messagePartCoreData.bj()) {
                i++;
                cqbd cqbdVarA5 = cqceVar.a();
                cqbdVarA5.I("Uploading attachments (all other cases)");
                cqbdVarA5.A("partId", messagePartCoreData.W());
                cqbdVarA5.r();
                arrayList.add(eiju.g(((cehg) this.f.b()).h(messagePartCoreData, cedpVar, optional)));
            } else {
                cqbd cqbdVarA6 = cqceVar.a();
                cqbdVarA6.I("Non-image attachment skipped");
                cqbdVarA6.A("partId", messagePartCoreData.W());
                cqbdVarA6.r();
            }
            if (z && i >= iIntValue) {
                cqbd cqbdVarC2 = cqceVar.c();
                cqbdVarC2.I("Max uploads reached");
                cqbdVarC2.y("attachment count", i);
                cqbdVarC2.r();
                break;
            }
        }
        if (i > 0) {
            cqbd cqbdVarA7 = cqceVar.a();
            cqbdVarA7.I("Uploading attachments");
            cqbdVarA7.y(" count", i);
            cqbdVarA7.r();
        }
        return eijx.j(arrayList).a(new Callable() { // from class: bvsk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final List list2 = arrayList;
                if (list2.isEmpty()) {
                    bvsl.a.m("Skipped attachment blob ID update");
                    return null;
                }
                final bvsl bvslVar = this.a;
                cqbd cqbdVarA8 = bvsl.a.a();
                cqbdVarA8.I("updateMessagePartBlobId for");
                cqbdVarA8.L("partFutures", list2);
                cqbdVarA8.r();
                ((dqsn) bvslVar.c.b()).d("UpdateMessagePartBlobId", new Runnable() { // from class: bvsi
                    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        eieu eieuVarK;
                        eieu eieuVarK2;
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            try {
                                MessagePartCoreData messagePartCoreData2 = (MessagePartCoreData) eork.q((eiju) it2.next());
                                String strN = messagePartCoreData2.N();
                                boolean zIsEmpty = TextUtils.isEmpty(strN);
                                bvsl bvslVar2 = bvslVar;
                                if (!zIsEmpty) {
                                    ConversationIdType conversationIdTypeA = messagePartCoreData2.A();
                                    MessageIdType messageIdTypeB = messagePartCoreData2.B();
                                    String strW = messagePartCoreData2.W();
                                    eieuVarK2 = eiiy.k("AttachmentToBlobstoreUploader#updateMessagePartBlobId");
                                    try {
                                        cqaz.h();
                                        bbae bbaeVar = (bbae) bvslVar2.d.b();
                                        String[] strArr = PartsTable.a;
                                        bsjh bsjhVar = new bsjh();
                                        bsjhVar.ap("updateMessagePartBlobId");
                                        int iIntValue2 = PartsTable.e().intValue();
                                        int iIntValue3 = PartsTable.e().intValue();
                                        if (iIntValue3 < 17020) {
                                            dqru.x("blob_id", iIntValue3);
                                        }
                                        if (iIntValue2 >= 17020) {
                                            dqru.v(bsjhVar.a, "blob_id", strN);
                                        }
                                        bbaeVar.f(conversationIdTypeA, messageIdTypeB, strW, bsjhVar);
                                        eieuVarK2.close();
                                        cqbd cqbdVarA9 = bvsl.a.a();
                                        cqbdVarA9.I("updated blob id for part");
                                        cqbdVarA9.A("partId", messagePartCoreData2.W());
                                        cqbdVarA9.r();
                                    } finally {
                                    }
                                }
                                String strQ = messagePartCoreData2.Q();
                                if (!TextUtils.isEmpty(strQ)) {
                                    ConversationIdType conversationIdTypeA2 = messagePartCoreData2.A();
                                    MessageIdType messageIdTypeB2 = messagePartCoreData2.B();
                                    String strW2 = messagePartCoreData2.W();
                                    eieuVarK = eiiy.k("AttachmentToBlobstoreUploader#updateMessagePartCompressedBlobId");
                                    try {
                                        cqaz.h();
                                        bbae bbaeVar2 = (bbae) bvslVar2.d.b();
                                        String[] strArr2 = PartsTable.a;
                                        bsjh bsjhVar2 = new bsjh();
                                        bsjhVar2.ap("updateMessagePartCompressedBlobId");
                                        int iIntValue4 = PartsTable.e().intValue();
                                        int iIntValue5 = PartsTable.e().intValue();
                                        if (iIntValue5 < 27000) {
                                            dqru.x("compressed_blob_id", iIntValue5);
                                        }
                                        if (iIntValue4 >= 27000) {
                                            dqru.v(bsjhVar2.a, "compressed_blob_id", strQ);
                                        }
                                        bbaeVar2.f(conversationIdTypeA2, messageIdTypeB2, strW2, bsjhVar2);
                                        eieuVarK.close();
                                        cqbd cqbdVarA10 = bvsl.a.a();
                                        cqbdVarA10.I("updated compressed blob id for part");
                                        cqbdVarA10.A("partId", messagePartCoreData2.W());
                                        cqbdVarA10.r();
                                    } finally {
                                    }
                                }
                                if (baja.c(messagePartCoreData2.bF())) {
                                    byte[] bArrBF = messagePartCoreData2.bF();
                                    eieuVarK2 = eiiy.k("AttachmentToBlobstoreUploader#updateMessagePartEncryptionKey");
                                    try {
                                        cqaz.h();
                                        String[] strArr3 = PartsTable.a;
                                        bsjh bsjhVar3 = new bsjh();
                                        bsjhVar3.ap("updateMessagePartEncryptionKey");
                                        int iIntValue6 = PartsTable.e().intValue();
                                        int iIntValue7 = PartsTable.e().intValue();
                                        if (iIntValue7 < 30040) {
                                            dqru.x("media_encryption_key", iIntValue7);
                                        }
                                        if (iIntValue6 >= 30040) {
                                            bsjhVar3.a.put("media_encryption_key", bArrBF);
                                        }
                                        bvslVar2.c(messagePartCoreData2, bsjhVar3);
                                        eieuVarK2.close();
                                        cqbd cqbdVarA11 = bvsl.a.a();
                                        cqbdVarA11.I("updated key for part");
                                        cqbdVarA11.A("partId", messagePartCoreData2.W());
                                        cqbdVarA11.r();
                                    } finally {
                                        try {
                                            eieuVarK2.close();
                                        } catch (Throwable th) {
                                            th.addSuppressed(th);
                                        }
                                    }
                                }
                                if (baja.c(messagePartCoreData2.bE())) {
                                    byte[] bArrBE = messagePartCoreData2.bE();
                                    eieuVarK = eiiy.k("AttachmentToBlobstoreUploader#updateMessagePartCompressedEncryptionKey");
                                    try {
                                        cqaz.h();
                                        String[] strArr4 = PartsTable.a;
                                        bsjh bsjhVar4 = new bsjh();
                                        bsjhVar4.ap("updateMessagePartCompressedEncryptionKey");
                                        int iIntValue8 = PartsTable.e().intValue();
                                        int iIntValue9 = PartsTable.e().intValue();
                                        if (iIntValue9 < 30040) {
                                            dqru.x("compressed_media_encryption_key", iIntValue9);
                                        }
                                        if (iIntValue8 >= 30040) {
                                            bsjhVar4.a.put("compressed_media_encryption_key", bArrBE);
                                        }
                                        bvslVar2.c(messagePartCoreData2, bsjhVar4);
                                        eieuVarK.close();
                                        cqbd cqbdVarA12 = bvsl.a.a();
                                        cqbdVarA12.I("updated key for compressed part");
                                        cqbdVarA12.A("partId", messagePartCoreData2.W());
                                        cqbdVarA12.r();
                                    } finally {
                                        try {
                                            eieuVarK.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            } catch (Exception e) {
                                bvsl.a.s("Error uploading attachment.", e);
                            }
                        }
                    }
                });
                return null;
            }
        }, this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(MessagePartCoreData messagePartCoreData, bsjh bsjhVar) {
        eieu eieuVarK = eiiy.k("AttachmentToBlobstoreUploader#updatePartRowIfExists");
        try {
            ((bbae) this.d.b()).f(messagePartCoreData.A(), messagePartCoreData.B(), messagePartCoreData.W(), bsjhVar);
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
