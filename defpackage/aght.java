package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aght extends cedn {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/net/cronet/AttachmentUploaderImpl");
    public static final cczv b = cdag.f(cdag.b, "upload_file_size_limit", 199229440);
    public final cehg c;
    public final ains d;
    public final eyde e;
    private final ConcurrentHashMap f = new ConcurrentHashMap();
    private final ConcurrentHashMap g = new ConcurrentHashMap();
    private final Context h;
    private final cqsu i;
    private final aipo j;
    private final eosc k;
    private final eosc l;
    private final fcsu m;
    private final cqmz n;
    private final cenj o;
    private final fcsu p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aght(Context context, cehg cehgVar, cqsu cqsuVar, ains ainsVar, aipo aipoVar, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar, eyde eydeVar, cqmz cqmzVar, cenj cenjVar, fcsu fcsuVar2) {
        this.h = context;
        this.c = cehgVar;
        this.i = cqsuVar;
        this.d = ainsVar;
        this.j = aipoVar;
        this.k = eoscVar;
        this.l = eoscVar2;
        this.m = fcsuVar;
        this.e = eydeVar;
        this.n = cqmzVar;
        this.o = cenjVar;
        this.p = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture b(String str) {
        return eork.h(new aghs(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e(Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final InputStream h(Uri uri) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream = this.h.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            return inputStreamOpenInputStream;
        }
        throw new FileNotFoundException("Could not open uri for upload: ".concat(String.valueOf(String.valueOf(uri))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void i(MessagePartCoreData messagePartCoreData, baja bajaVar) {
        messagePartCoreData.ap(bajaVar.d());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void j(MessagePartCoreData messagePartCoreData, baja bajaVar) {
        messagePartCoreData.ay(bajaVar.d());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(MessagePartCoreData messagePartCoreData) {
        ConversationIdType conversationIdTypeA = messagePartCoreData.A();
        MessageIdType messageIdTypeB = messagePartCoreData.B();
        String strW = messagePartCoreData.W();
        eieu eieuVarK = eiiy.k("AttachmentUploaderImpl#updateMessagePartCompressedBlobUploadPermanentFailure");
        try {
            cqaz.h();
            bbae bbaeVar = (bbae) this.m.b();
            String[] strArr = PartsTable.a;
            bsjh bsjhVar = new bsjh();
            bsjhVar.ap("updateMessagePartCompressedBlobUploadPermanentFailure");
            int iIntValue = PartsTable.e().intValue();
            int iIntValue2 = PartsTable.e().intValue();
            if (iIntValue2 < 27000) {
                dqru.x("compressed_blob_upload_permanent_failure", iIntValue2);
            }
            if (iIntValue >= 27000) {
                bsjhVar.a.put("compressed_blob_upload_permanent_failure", (Boolean) true);
            }
            bbaeVar.f(conversationIdTypeA, messageIdTypeB, strW, bsjhVar);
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l(MessagePartCoreData messagePartCoreData) {
        ConversationIdType conversationIdTypeA = messagePartCoreData.A();
        MessageIdType messageIdTypeB = messagePartCoreData.B();
        String strW = messagePartCoreData.W();
        eieu eieuVarK = eiiy.k("AttachmentUploaderImpl#updateMessagePartBlobUploadPermanentFailure");
        try {
            cqaz.h();
            bbae bbaeVar = (bbae) this.m.b();
            String[] strArr = PartsTable.a;
            bsjh bsjhVar = new bsjh();
            bsjhVar.ap("updateMessagePartBlobUploadPermanentFailure");
            int iIntValue = PartsTable.e().intValue();
            int iIntValue2 = PartsTable.e().intValue();
            if (iIntValue2 < 18000) {
                dqru.x("blob_upload_permanent_failure", iIntValue2);
            }
            if (iIntValue >= 18000) {
                bsjhVar.a.put("blob_upload_permanent_failure", (Boolean) true);
            }
            bbaeVar.f(conversationIdTypeA, messageIdTypeB, strW, bsjhVar);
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean m(String str, int i) {
        if (!le.k(str)) {
            eksp ekspVar = cqmc.a;
            if (i == 1 || i == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean n(MessagePartCoreData messagePartCoreData, int i, Uri uri, InputStream inputStream) {
        boolean z = true;
        String str = (i == 2 || i == 1) ? "Bugle.Ditto.Attachment.EncryptSmallImage.Latency" : "Bugle.Ditto.Attachment.Encrypt.Latency";
        String strValueOf = String.valueOf(messagePartCoreData.B());
        String strW = messagePartCoreData.W();
        String strValueOf2 = String.valueOf(strValueOf);
        String strValueOf3 = String.valueOf(strW);
        aipo aipoVar = this.j;
        String strConcat = strValueOf2.concat(strValueOf3);
        aipoVar.c(str, strConcat);
        File fileH = axiz.h(uri, this.h);
        int i2 = i - 1;
        baja bajaVar = i2 != 1 ? new baja(messagePartCoreData.bF()) : new baja(messagePartCoreData.bE());
        if (!bajaVar.b()) {
            bajaVar = baja.a();
        }
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileH);
                try {
                    this.c.D(inputStream, fileOutputStream, bajaVar);
                    if (i2 == 0) {
                        j(messagePartCoreData, bajaVar);
                        i(messagePartCoreData, bajaVar);
                    } else if (i2 != 1) {
                        j(messagePartCoreData, bajaVar);
                    } else {
                        i(messagePartCoreData, bajaVar);
                    }
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } finally {
                this.j.m(str, strConcat);
            }
        } catch (IOException | GeneralSecurityException e) {
            cqca.p("BugleNetwork", e, "Failed to encrypt attachment, uploading raw instead");
            axiz.i(this.h, uri);
            z = false;
        }
        return z;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02bd A[Catch: Exception -> 0x0381, TryCatch #11 {Exception -> 0x0381, blocks: (B:86:0x01e6, B:89:0x01fc, B:93:0x021d, B:95:0x027f, B:96:0x0286, B:98:0x028c, B:100:0x02ae, B:109:0x0351, B:99:0x02aa, B:101:0x02bd, B:103:0x02df, B:104:0x02e6, B:108:0x034d), top: B:155:0x01e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cc A[Catch: Exception -> 0x0392, TryCatch #9 {Exception -> 0x0392, blocks: (B:23:0x00c6, B:25:0x00cc, B:28:0x00de, B:31:0x00ea, B:56:0x013a, B:58:0x0156, B:59:0x015f, B:61:0x016f, B:76:0x0195, B:75:0x0184, B:71:0x017f, B:70:0x017c, B:77:0x01ac, B:79:0x01bf, B:81:0x01c8, B:85:0x01df, B:83:0x01d5, B:84:0x01da, B:35:0x00f5, B:37:0x00fb, B:39:0x0112, B:41:0x0118, B:45:0x0122, B:47:0x012a, B:55:0x0139, B:54:0x0136, B:78:0x01b4, B:51:0x0131, B:46:0x0126), top: B:152:0x00c6, inners: #1, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0122 A[Catch: Exception -> 0x0392, TRY_LEAVE, TryCatch #9 {Exception -> 0x0392, blocks: (B:23:0x00c6, B:25:0x00cc, B:28:0x00de, B:31:0x00ea, B:56:0x013a, B:58:0x0156, B:59:0x015f, B:61:0x016f, B:76:0x0195, B:75:0x0184, B:71:0x017f, B:70:0x017c, B:77:0x01ac, B:79:0x01bf, B:81:0x01c8, B:85:0x01df, B:83:0x01d5, B:84:0x01da, B:35:0x00f5, B:37:0x00fb, B:39:0x0112, B:41:0x0118, B:45:0x0122, B:47:0x012a, B:55:0x0139, B:54:0x0136, B:78:0x01b4, B:51:0x0131, B:46:0x0126), top: B:152:0x00c6, inners: #1, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c8 A[Catch: Exception -> 0x0392, TryCatch #9 {Exception -> 0x0392, blocks: (B:23:0x00c6, B:25:0x00cc, B:28:0x00de, B:31:0x00ea, B:56:0x013a, B:58:0x0156, B:59:0x015f, B:61:0x016f, B:76:0x0195, B:75:0x0184, B:71:0x017f, B:70:0x017c, B:77:0x01ac, B:79:0x01bf, B:81:0x01c8, B:85:0x01df, B:83:0x01d5, B:84:0x01da, B:35:0x00f5, B:37:0x00fb, B:39:0x0112, B:41:0x0118, B:45:0x0122, B:47:0x012a, B:55:0x0139, B:54:0x0136, B:78:0x01b4, B:51:0x0131, B:46:0x0126), top: B:152:0x00c6, inners: #1, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01fc A[Catch: Exception -> 0x0381, TRY_ENTER, TryCatch #11 {Exception -> 0x0381, blocks: (B:86:0x01e6, B:89:0x01fc, B:93:0x021d, B:95:0x027f, B:96:0x0286, B:98:0x028c, B:100:0x02ae, B:109:0x0351, B:99:0x02aa, B:101:0x02bd, B:103:0x02df, B:104:0x02e6, B:108:0x034d), top: B:155:0x01e6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju a(ezns eznsVar, Optional optional, MessagePartCoreData messagePartCoreData, final String str, final boolean z) throws IOException {
        int i;
        int i2;
        Uri uriD;
        final MessagePartCoreData messagePartCoreData2;
        final Uri uri;
        eycl eyclVar;
        Uri uriT;
        long jA;
        InputStream inputStreamH;
        byte[] bArrP;
        boolean zN;
        InputStream inputStreamH2;
        final eycl eyclVar2;
        ListenableFuture listenableFutureB;
        final eycl eyclVar3;
        int i3;
        int iC;
        if (str != null) {
            this.j.c(str, String.valueOf(String.valueOf(messagePartCoreData.B())).concat(String.valueOf(messagePartCoreData.W())));
        }
        cehg cehgVar = this.c;
        long jA2 = cehgVar.a(messagePartCoreData);
        cczv cczvVar = b;
        if (((Long) cczvVar.e()).longValue() > 0 && jA2 > ((Long) cczvVar.e()).longValue()) {
            l(messagePartCoreData);
            return eijx.d(new aghs("Skip uploading since the file size is too big. PartId: " + messagePartCoreData.W() + ", messageID: " + String.valueOf(messagePartCoreData.B()) + ", uri: " + String.valueOf(messagePartCoreData.t()) + ", size: " + jA2 + ", limit: " + String.valueOf(cczvVar.e())));
        }
        try {
            if (messagePartCoreData.bj()) {
                if (!cehgVar.G(messagePartCoreData)) {
                    i2 = 1;
                } else if (z) {
                    i2 = 2;
                } else {
                    i = 3;
                }
                uriD = axiz.d(null, this.h);
                uriT = messagePartCoreData.t();
                if (uriT != null) {
                    messagePartCoreData2 = messagePartCoreData;
                    uri = uriD;
                    try {
                        throw new IllegalStateException("Cannot get data stream with null contentUri.");
                    } catch (Exception e) {
                        e = e;
                        eyclVar = null;
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "BugleNetwork");
                        ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarJ).g(e);
                        ekrdVar.X(cqnc.b, messagePartCoreData2.B());
                        ekrdVar.X(cqnc.v, messagePartCoreData2.W());
                        ekrdVar.X(cqnc.D, e(messagePartCoreData2.t()));
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/net/cronet/AttachmentUploaderImpl", "uploadAttachmentArray", 688, "AttachmentUploaderImpl.java")).q("Unable to open the file to upload to blobstore");
                        f(str, z, messagePartCoreData2, eyclVar, uri);
                        return eijx.d(e);
                    }
                }
                cqsu cqsuVar = this.i;
                int iB = cqsuVar.b(uriT, messagePartCoreData.R());
                if (messagePartCoreData.bj() && (z || m(messagePartCoreData.R(), iB))) {
                    Uri uriT2 = messagePartCoreData.t();
                    if (uriT2 == null) {
                        bArrP = null;
                        i3 = iB;
                    } else {
                        if (z && cehgVar.G(messagePartCoreData)) {
                            i3 = iB;
                            bArrP = cqsuVar.p(messagePartCoreData.R(), uriT2, messagePartCoreData.v(), messagePartCoreData.c(), messagePartCoreData.b());
                            if (bArrP == null && cqca.q("BugleNetwork", 2)) {
                                cqca.l("BugleNetwork", "Image scaling failed.");
                            }
                            if (bArrP == null) {
                                InputStream inputStreamH3 = h(uriT2);
                                try {
                                    byte[] bArrB = elec.b(inputStreamH3);
                                    inputStreamH3.close();
                                    bArrP = bArrB;
                                } finally {
                                }
                            }
                        } else {
                            i3 = iB;
                        }
                        bArrP = null;
                        if (bArrP == null) {
                        }
                    }
                    cqaz.m(bArrP, String.format("Could not load image attachment for upload with uri %s", messagePartCoreData.t()));
                    if (m(messagePartCoreData.R(), i3)) {
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrP, 0, bArrP.length);
                        eksp ekspVar = cqmc.a;
                        try {
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrP);
                            try {
                                iC = new lru(byteArrayInputStream).c("Orientation", 1);
                                try {
                                    byteArrayInputStream.close();
                                } catch (IOException e2) {
                                    e = e2;
                                    ((eksl) ((eksl) ((eksl) cqmc.a.i()).g(e)).h("com/google/android/apps/messaging/shared/util/exif/JpegUtil", "correctBitmapOrientation", '%', "JpegUtil.java")).q("Failed to retrieve the ExifInterface");
                                    Bitmap bitmapA = cqmc.a(bitmapDecodeByteArray, iC);
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    bitmapA.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                    bArrP = byteArrayOutputStream.toByteArray();
                                    bitmapA.recycle();
                                    jA = bArrP.length;
                                    inputStreamH = new ByteArrayInputStream(bArrP);
                                    zN = n(messagePartCoreData, i2, uriD, inputStreamH);
                                    inputStreamH.close();
                                    if (zN) {
                                    }
                                    eyclVar2 = new eycl(inputStreamH2, jA, 1048576);
                                    String str2 = "Bugle";
                                    if (((Boolean) cdip.a.e()).booleanValue()) {
                                    }
                                    eyclVar3 = eyclVar2;
                                    messagePartCoreData2 = messagePartCoreData;
                                    final int i4 = i2;
                                    uri = uriD;
                                    try {
                                        eyclVar2 = eyclVar3;
                                    } catch (Exception e3) {
                                        e = e3;
                                        eyclVar2 = eyclVar3;
                                    }
                                    try {
                                        return eiju.g(listenableFutureB).i(new eooz() { // from class: agho
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj) {
                                                aght aghtVar = this.a;
                                                String str3 = str;
                                                boolean z2 = z;
                                                MessagePartCoreData messagePartCoreData3 = messagePartCoreData2;
                                                eycb eycbVar = eyclVar3;
                                                eycy eycyVar = (eycy) obj;
                                                aghtVar.f(str3, z2, messagePartCoreData3, eycbVar, uri);
                                                if (eycbVar.e() != -1) {
                                                    aghtVar.d.g("Bugle.Ditto.Blobstore.Attachment.Uploaded.Bytes", eycbVar.e());
                                                }
                                                int i5 = i4;
                                                if (eycyVar != null && eycyVar.b()) {
                                                    eycx eycxVar = eycyVar.a;
                                                    if (!eycxVar.a()) {
                                                        aghtVar.g(messagePartCoreData3, i5);
                                                    }
                                                    return eork.h(eycxVar);
                                                }
                                                if (eycyVar == null || !eycyVar.a()) {
                                                    return eork.h(new aghs("unknown result uploading media to blobstore: messageID: " + String.valueOf(messagePartCoreData3.B()) + ", partID: " + messagePartCoreData3.W() + ", uri: " + String.valueOf(messagePartCoreData3.t()) + ", result: " + String.valueOf(eycyVar)));
                                                }
                                                ekrw ekrwVarE = aght.a.e();
                                                ekrwVarE.X(eksq.a, "BugleNetwork");
                                                ekrd ekrdVar2 = (ekrd) ekrwVarE;
                                                ekrdVar2.X(cqnc.b, messagePartCoreData3.B());
                                                ekrdVar2.X(cqnc.v, messagePartCoreData3.W());
                                                ekrdVar2.X(cqnc.D, aght.e(messagePartCoreData3.t()));
                                                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/net/cronet/AttachmentUploaderImpl", "uploadAttachmentArray", 649, "AttachmentUploaderImpl.java")).t("ImageSizeType: %s", i5 != 1 ? i5 != 2 ? i5 != 3 ? "NON_IMAGE" : "FULL_SIZE_IMAGE" : "COMPRESSED_IMAGE" : "SMALL_IMAGE");
                                                eycf eycfVar = eycyVar.b;
                                                int i6 = eycfVar.a;
                                                if (i6 != 200) {
                                                    if (i6 == 413) {
                                                        cqca.d("BugleNetwork", "Error response code: %s, partId: %s, handling permanentUploadFailure", Integer.valueOf(i6), messagePartCoreData3.W());
                                                        aghtVar.g(messagePartCoreData3, i5);
                                                    } else if (i6 == 400) {
                                                        i6 = 400;
                                                        cqca.d("BugleNetwork", "Error response code: %s, partId: %s, handling permanentUploadFailure", Integer.valueOf(i6), messagePartCoreData3.W());
                                                        aghtVar.g(messagePartCoreData3, i5);
                                                    }
                                                    return aght.b(a.g(i6, "non-200 result uploading media "));
                                                }
                                                InputStream inputStream = eycfVar.c;
                                                if (inputStream == null) {
                                                    return aght.b("no response body when uploading media");
                                                }
                                                try {
                                                    ezsk ezskVar = (ezsk) evsn.parseFrom(ezsk.a, elec.b(inputStream));
                                                    if ((ezskVar.b & 2) != 0) {
                                                        ezop ezopVar = ezskVar.c;
                                                        if (ezopVar == null) {
                                                            ezopVar = ezop.a;
                                                        }
                                                        if (!ezopVar.b.isEmpty()) {
                                                            int i7 = i5 - 1;
                                                            if (i7 == 0) {
                                                                ezop ezopVar2 = ezskVar.c;
                                                                if (ezopVar2 == null) {
                                                                    ezopVar2 = ezop.a;
                                                                }
                                                                messagePartCoreData3.an(ezopVar2.b);
                                                                ezop ezopVar3 = ezskVar.c;
                                                                if (ezopVar3 == null) {
                                                                    ezopVar3 = ezop.a;
                                                                }
                                                                messagePartCoreData3.al(ezopVar3.b);
                                                            } else if (i7 != 1) {
                                                                ezop ezopVar4 = ezskVar.c;
                                                                if (ezopVar4 == null) {
                                                                    ezopVar4 = ezop.a;
                                                                }
                                                                messagePartCoreData3.al(ezopVar4.b);
                                                            } else {
                                                                ezop ezopVar5 = ezskVar.c;
                                                                if (ezopVar5 == null) {
                                                                    ezopVar5 = ezop.a;
                                                                }
                                                                messagePartCoreData3.an(ezopVar5.b);
                                                            }
                                                            cqca.c("BugleNetwork", "Successfully uploaded attachment for part " + messagePartCoreData3.W());
                                                            return eork.i(messagePartCoreData3);
                                                        }
                                                    }
                                                    return aght.b("Media upload failed: mediaId not found in response");
                                                } catch (IOException e4) {
                                                    return eork.h(e4);
                                                }
                                            }
                                        }, this.k).e(Throwable.class, new ejvr() { // from class: aghp
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                ekrw ekrwVarJ2 = aght.a.j();
                                                ekrwVarJ2.X(eksq.a, "BugleNetwork");
                                                ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ2).g((Throwable) obj);
                                                MessagePartCoreData messagePartCoreData3 = messagePartCoreData2;
                                                ekrdVar2.X(cqnc.b, messagePartCoreData3.B());
                                                ekrdVar2.X(cqnc.v, messagePartCoreData3.W());
                                                ekrdVar2.X(cqnc.D, aght.e(messagePartCoreData3.t()));
                                                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/net/cronet/AttachmentUploaderImpl", "uploadAttachmentArray", 677, "AttachmentUploaderImpl.java")).q("Error during attachment upload: messageID");
                                                return messagePartCoreData3;
                                            }
                                        }, this.l);
                                    } catch (Exception e4) {
                                        e = e4;
                                        eyclVar = eyclVar2;
                                        ekrw ekrwVarJ2 = a.j();
                                        ekrwVarJ2.X(eksq.a, "BugleNetwork");
                                        ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
                                        ekrdVar2.X(cqnc.b, messagePartCoreData2.B());
                                        ekrdVar2.X(cqnc.v, messagePartCoreData2.W());
                                        ekrdVar2.X(cqnc.D, e(messagePartCoreData2.t()));
                                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/net/cronet/AttachmentUploaderImpl", "uploadAttachmentArray", 688, "AttachmentUploaderImpl.java")).q("Unable to open the file to upload to blobstore");
                                        f(str, z, messagePartCoreData2, eyclVar, uri);
                                        return eijx.d(e);
                                    }
                                }
                            } catch (Throwable th) {
                                try {
                                    byteArrayInputStream.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        } catch (IOException e5) {
                            e = e5;
                            iC = 1;
                        }
                        Bitmap bitmapA2 = cqmc.a(bitmapDecodeByteArray, iC);
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        bitmapA2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
                        bArrP = byteArrayOutputStream2.toByteArray();
                        bitmapA2.recycle();
                    }
                    jA = bArrP.length;
                    inputStreamH = new ByteArrayInputStream(bArrP);
                } else {
                    jA = this.n.a(uriT);
                    inputStreamH = h(uriT);
                    bArrP = null;
                }
                zN = n(messagePartCoreData, i2, uriD, inputStreamH);
                inputStreamH.close();
                if (zN) {
                    inputStreamH2 = bArrP == null ? h(uriT) : new ByteArrayInputStream(bArrP);
                } else {
                    jA = this.n.a(uriD);
                    inputStreamH2 = h(uriD);
                }
                eyclVar2 = new eycl(inputStreamH2, jA, 1048576);
                try {
                    String str22 = "Bugle";
                    if (((Boolean) cdip.a.e()).booleanValue()) {
                        eyda eydaVar = new eyda();
                        eydaVar.a = 5L;
                        eydb eydbVar = new eydb(eydaVar);
                        eyce eyceVar = new eyce();
                        eyceVar.e("X-Goog-Upload-Header-Content-Length", Long.toString(eyclVar2.e()));
                        String strR = messagePartCoreData.R();
                        if (strR != null) {
                            eyceVar.e("X-Goog-Upload-Header-Content-Type", ejuf.c(strR));
                        }
                        ezsh ezshVar = (ezsh) ezsi.a.createBuilder();
                        ezpo ezpoVarA = this.o.a("Bugle");
                        evqs evqsVar = eznsVar.b;
                        ezpoVarA.copyOnWrite();
                        ezpp ezppVar = (ezpp) ezpoVarA.instance;
                        ezpp ezppVar2 = ezpp.a;
                        evqsVar.getClass();
                        ezppVar.f = evqsVar;
                        ezshVar.copyOnWrite();
                        ezsi ezsiVar = (ezsi) ezshVar.instance;
                        ezpp ezppVar3 = (ezpp) ezpoVarA.build();
                        ezppVar3.getClass();
                        ezsiVar.c = ezppVar3;
                        ezsiVar.b |= 1;
                        ezshVar.copyOnWrite();
                        ((ezsi) ezshVar.instance).d = 1;
                        try {
                            eycv eycvVarB = this.e.b((String) cefs.a.e(), eyceVar, eyclVar2, Base64.encodeToString(((ezsi) ezshVar.build()).toByteArray(), 2), eydbVar);
                            eyclVar2 = eyclVar2;
                            listenableFutureB = eycvVarB.b();
                        } catch (Exception e6) {
                            e = e6;
                            messagePartCoreData2 = messagePartCoreData;
                            uri = uriD;
                            eyclVar2 = eyclVar2;
                            eyclVar = eyclVar2;
                            ekrw ekrwVarJ22 = a.j();
                            ekrwVarJ22.X(eksq.a, "BugleNetwork");
                            ekrd ekrdVar22 = (ekrd) ((ekrd) ekrwVarJ22).g(e);
                            ekrdVar22.X(cqnc.b, messagePartCoreData2.B());
                            ekrdVar22.X(cqnc.v, messagePartCoreData2.W());
                            ekrdVar22.X(cqnc.D, e(messagePartCoreData2.t()));
                            ((ekrd) ekrdVar22.h("com/google/android/apps/messaging/net/cronet/AttachmentUploaderImpl", "uploadAttachmentArray", 688, "AttachmentUploaderImpl.java")).q("Unable to open the file to upload to blobstore");
                            f(str, z, messagePartCoreData2, eyclVar, uri);
                            return eijx.d(e);
                        }
                    } else {
                        eyda eydaVar2 = new eyda();
                        eydaVar2.a = 5L;
                        final eydb eydbVar2 = new eydb(eydaVar2);
                        ezsh ezshVar2 = (ezsh) ezsi.a.createBuilder();
                        cenj cenjVar = this.o;
                        if (true == optional.isPresent()) {
                            str22 = "GDitto";
                        }
                        ezpo ezpoVarA2 = cenjVar.a(str22);
                        evqs evqsVar2 = eznsVar.b;
                        ezpoVarA2.copyOnWrite();
                        ezpp ezppVar4 = (ezpp) ezpoVarA2.instance;
                        ezpp ezppVar5 = ezpp.a;
                        evqsVar2.getClass();
                        ezppVar4.f = evqsVar2;
                        ezshVar2.copyOnWrite();
                        ezsi ezsiVar2 = (ezsi) ezshVar2.instance;
                        ezpp ezppVar6 = (ezpp) ezpoVarA2.build();
                        ezppVar6.getClass();
                        ezsiVar2.c = ezppVar6;
                        ezsiVar2.b |= 1;
                        ezshVar2.copyOnWrite();
                        ((ezsi) ezshVar2.instance).d = 1;
                        final String strEncodeToString = Base64.encodeToString(((ezsi) ezshVar2.build()).toByteArray(), 2);
                        final String str3 = (String) cefs.a.e();
                        final eyce eyceVar2 = new eyce();
                        eyceVar2.e("X-Goog-Upload-Header-Content-Length", Long.toString(eyclVar2.e()));
                        String strR2 = messagePartCoreData.R();
                        if (strR2 != null) {
                            eyceVar2.e("X-Goog-Upload-Header-Content-Type", ejuf.c(strR2));
                        }
                        listenableFutureB = (optional.isPresent() ? ((aghy) this.p.b()).a((efwo) optional.get()).h(new ejvr() { // from class: aghm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                aghw aghwVar = (aghw) obj;
                                ekrg ekrgVar = aght.a;
                                String str4 = aghwVar.a;
                                String str5 = aghwVar.b;
                                eyce eyceVar3 = eyceVar2;
                                eyceVar3.e(str4, str5);
                                return eyceVar3;
                            }
                        }, this.l) : eijx.e(eyceVar2)).i(new eooz() { // from class: aghr
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj) {
                                return this.a.e.b(str3, (eyce) obj, eyclVar2, strEncodeToString, eydbVar2).b();
                            }
                        }, this.l);
                    }
                    eyclVar3 = eyclVar2;
                    messagePartCoreData2 = messagePartCoreData;
                    final int i42 = i2;
                    uri = uriD;
                    eyclVar2 = eyclVar3;
                    return eiju.g(listenableFutureB).i(new eooz() { // from class: agho
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            aght aghtVar = this.a;
                            String str32 = str;
                            boolean z2 = z;
                            MessagePartCoreData messagePartCoreData3 = messagePartCoreData2;
                            eycb eycbVar = eyclVar3;
                            eycy eycyVar = (eycy) obj;
                            aghtVar.f(str32, z2, messagePartCoreData3, eycbVar, uri);
                            if (eycbVar.e() != -1) {
                                aghtVar.d.g("Bugle.Ditto.Blobstore.Attachment.Uploaded.Bytes", eycbVar.e());
                            }
                            int i5 = i42;
                            if (eycyVar != null && eycyVar.b()) {
                                eycx eycxVar = eycyVar.a;
                                if (!eycxVar.a()) {
                                    aghtVar.g(messagePartCoreData3, i5);
                                }
                                return eork.h(eycxVar);
                            }
                            if (eycyVar == null || !eycyVar.a()) {
                                return eork.h(new aghs("unknown result uploading media to blobstore: messageID: " + String.valueOf(messagePartCoreData3.B()) + ", partID: " + messagePartCoreData3.W() + ", uri: " + String.valueOf(messagePartCoreData3.t()) + ", result: " + String.valueOf(eycyVar)));
                            }
                            ekrw ekrwVarE = aght.a.e();
                            ekrwVarE.X(eksq.a, "BugleNetwork");
                            ekrd ekrdVar23 = (ekrd) ekrwVarE;
                            ekrdVar23.X(cqnc.b, messagePartCoreData3.B());
                            ekrdVar23.X(cqnc.v, messagePartCoreData3.W());
                            ekrdVar23.X(cqnc.D, aght.e(messagePartCoreData3.t()));
                            ((ekrd) ekrdVar23.h("com/google/android/apps/messaging/net/cronet/AttachmentUploaderImpl", "uploadAttachmentArray", 649, "AttachmentUploaderImpl.java")).t("ImageSizeType: %s", i5 != 1 ? i5 != 2 ? i5 != 3 ? "NON_IMAGE" : "FULL_SIZE_IMAGE" : "COMPRESSED_IMAGE" : "SMALL_IMAGE");
                            eycf eycfVar = eycyVar.b;
                            int i6 = eycfVar.a;
                            if (i6 != 200) {
                                if (i6 == 413) {
                                    cqca.d("BugleNetwork", "Error response code: %s, partId: %s, handling permanentUploadFailure", Integer.valueOf(i6), messagePartCoreData3.W());
                                    aghtVar.g(messagePartCoreData3, i5);
                                } else if (i6 == 400) {
                                    i6 = 400;
                                    cqca.d("BugleNetwork", "Error response code: %s, partId: %s, handling permanentUploadFailure", Integer.valueOf(i6), messagePartCoreData3.W());
                                    aghtVar.g(messagePartCoreData3, i5);
                                }
                                return aght.b(a.g(i6, "non-200 result uploading media "));
                            }
                            InputStream inputStream = eycfVar.c;
                            if (inputStream == null) {
                                return aght.b("no response body when uploading media");
                            }
                            try {
                                ezsk ezskVar = (ezsk) evsn.parseFrom(ezsk.a, elec.b(inputStream));
                                if ((ezskVar.b & 2) != 0) {
                                    ezop ezopVar = ezskVar.c;
                                    if (ezopVar == null) {
                                        ezopVar = ezop.a;
                                    }
                                    if (!ezopVar.b.isEmpty()) {
                                        int i7 = i5 - 1;
                                        if (i7 == 0) {
                                            ezop ezopVar2 = ezskVar.c;
                                            if (ezopVar2 == null) {
                                                ezopVar2 = ezop.a;
                                            }
                                            messagePartCoreData3.an(ezopVar2.b);
                                            ezop ezopVar3 = ezskVar.c;
                                            if (ezopVar3 == null) {
                                                ezopVar3 = ezop.a;
                                            }
                                            messagePartCoreData3.al(ezopVar3.b);
                                        } else if (i7 != 1) {
                                            ezop ezopVar4 = ezskVar.c;
                                            if (ezopVar4 == null) {
                                                ezopVar4 = ezop.a;
                                            }
                                            messagePartCoreData3.al(ezopVar4.b);
                                        } else {
                                            ezop ezopVar5 = ezskVar.c;
                                            if (ezopVar5 == null) {
                                                ezopVar5 = ezop.a;
                                            }
                                            messagePartCoreData3.an(ezopVar5.b);
                                        }
                                        cqca.c("BugleNetwork", "Successfully uploaded attachment for part " + messagePartCoreData3.W());
                                        return eork.i(messagePartCoreData3);
                                    }
                                }
                                return aght.b("Media upload failed: mediaId not found in response");
                            } catch (IOException e42) {
                                return eork.h(e42);
                            }
                        }
                    }, this.k).e(Throwable.class, new ejvr() { // from class: aghp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            ekrw ekrwVarJ23 = aght.a.j();
                            ekrwVarJ23.X(eksq.a, "BugleNetwork");
                            ekrd ekrdVar23 = (ekrd) ((ekrd) ekrwVarJ23).g((Throwable) obj);
                            MessagePartCoreData messagePartCoreData3 = messagePartCoreData2;
                            ekrdVar23.X(cqnc.b, messagePartCoreData3.B());
                            ekrdVar23.X(cqnc.v, messagePartCoreData3.W());
                            ekrdVar23.X(cqnc.D, aght.e(messagePartCoreData3.t()));
                            ((ekrd) ekrdVar23.h("com/google/android/apps/messaging/net/cronet/AttachmentUploaderImpl", "uploadAttachmentArray", 677, "AttachmentUploaderImpl.java")).q("Error during attachment upload: messageID");
                            return messagePartCoreData3;
                        }
                    }, this.l);
                } catch (Exception e7) {
                    e = e7;
                    messagePartCoreData2 = messagePartCoreData;
                    uri = uriD;
                }
            } else {
                i = 4;
            }
            uriT = messagePartCoreData.t();
            if (uriT != null) {
            }
        } catch (Exception e8) {
            e = e8;
            messagePartCoreData2 = messagePartCoreData;
            uri = uriD;
            eyclVar = null;
            ekrw ekrwVarJ222 = a.j();
            ekrwVarJ222.X(eksq.a, "BugleNetwork");
            ekrd ekrdVar222 = (ekrd) ((ekrd) ekrwVarJ222).g(e);
            ekrdVar222.X(cqnc.b, messagePartCoreData2.B());
            ekrdVar222.X(cqnc.v, messagePartCoreData2.W());
            ekrdVar222.X(cqnc.D, e(messagePartCoreData2.t()));
            ((ekrd) ekrdVar222.h("com/google/android/apps/messaging/net/cronet/AttachmentUploaderImpl", "uploadAttachmentArray", 688, "AttachmentUploaderImpl.java")).q("Unable to open the file to upload to blobstore");
            f(str, z, messagePartCoreData2, eyclVar, uri);
            return eijx.d(e);
        }
        i2 = i;
        uriD = axiz.d(null, this.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cedn
    public final ListenableFuture c(final ezns eznsVar, final Optional optional, final MessagePartCoreData messagePartCoreData) {
        ConcurrentHashMap concurrentHashMap = this.f;
        String strW = messagePartCoreData.W();
        ejxr ejxrVar = (ejxr) concurrentHashMap.get(strW);
        if (ejxrVar == null) {
            concurrentHashMap.putIfAbsent(strW, ejxx.a(new ejxr() { // from class: aghn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    MessagePartCoreData messagePartCoreData2 = messagePartCoreData;
                    String str = true != messagePartCoreData2.bj() ? null : "Bugle.Ditto.UploadEncryptedFullSizeImageToBlobstore.Latency";
                    return this.a.a(eznsVar, optional, messagePartCoreData2, str, false);
                }
            }));
            cqca.i("BugleNetwork", "Uploading attachment for part ".concat(String.valueOf(strW)));
            ejxrVar = (ejxr) concurrentHashMap.get(strW);
        } else {
            cqca.c("BugleNetwork", a.a(strW, "Already uploading part ", ", skipping"));
        }
        return (ListenableFuture) ejxrVar.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cedn
    public final ListenableFuture d(final ezns eznsVar, final Optional optional, final MessagePartCoreData messagePartCoreData) {
        ConcurrentHashMap concurrentHashMap = this.g;
        String strW = messagePartCoreData.W();
        ejxr ejxrVar = (ejxr) concurrentHashMap.get(strW);
        if (ejxrVar == null) {
            concurrentHashMap.putIfAbsent(strW, ejxx.a(new ejxr() { // from class: aghq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    aght aghtVar = this.a;
                    MessagePartCoreData messagePartCoreData2 = messagePartCoreData;
                    String str = null;
                    if (messagePartCoreData2.bj() && aghtVar.c.G(messagePartCoreData2)) {
                        str = "Bugle.Ditto.UploadEncryptedCompressedImageToBlobstore.Latency";
                    }
                    String str2 = str;
                    return aghtVar.a(eznsVar, optional, messagePartCoreData2, str2, true);
                }
            }));
            cqca.i("BugleNetwork", "Uploading attachment for part ".concat(String.valueOf(strW)));
            ejxrVar = (ejxr) concurrentHashMap.get(strW);
        } else {
            cqca.c("BugleNetwork", a.a(strW, "Already uploading part ", ", skipping"));
        }
        return (ListenableFuture) ejxrVar.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(String str, boolean z, MessagePartCoreData messagePartCoreData, eycb eycbVar, Uri uri) {
        String strW = messagePartCoreData.W();
        if (str != null) {
            this.j.m(str, String.valueOf(String.valueOf(messagePartCoreData.B())).concat(String.valueOf(strW)));
        }
        if (z) {
            this.g.remove(strW);
        } else {
            this.f.remove(strW);
        }
        if (eycbVar != null) {
            try {
                eycbVar.close();
            } catch (IOException e) {
                cqca.h("BugleNetwork", e, "Could not close the uploader's data stream.");
            }
        }
        if (uri != null) {
            axiz.i(this.h, uri);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(MessagePartCoreData messagePartCoreData, int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            l(messagePartCoreData);
            k(messagePartCoreData);
        } else if (i2 != 1) {
            l(messagePartCoreData);
        } else {
            k(messagePartCoreData);
        }
    }
}
