package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.google.android.apps.messaging.shared.datamodel.action.ProcessExpressiveStickerAttachmentAction;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ceag {
    public static final cczi a;
    private static final int b;
    private static final String c;
    private static final String d;
    private static final String e;
    private final Context f;
    private final cogw g;
    private final fcsu h;
    private final cqmp i;
    private final cmum j;
    private final cqsu k;
    private final bbfk l;
    private final cqmz m;
    private final ains n;
    private final cped o;
    private final ckww p;
    private final apth q;
    private final arwc r;
    private final axws s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        int millis = (int) TimeUnit.SECONDS.toMillis(5L);
        b = millis;
        c = "<par dur=\"" + millis + "ms\"><img src=\"%s\" region=\"Image\" /></par>";
        d = "<par dur=\"" + millis + "ms\"><text src=\"%s\" region=\"Text\" /></par>";
        e = "<par dur=\"" + millis + "ms\"><ref src=\"%s\" /></par>";
        a = cdag.e(cdag.b, "max_image_width_height_rcs", 131072);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ceag(Context context, cogw cogwVar, fcsu fcsuVar, cqmp cqmpVar, cmum cmumVar, cqsu cqsuVar, bbfk bbfkVar, cqmz cqmzVar, ains ainsVar, cped cpedVar, axws axwsVar, ckww ckwwVar, apth apthVar, arwc arwcVar) {
        this.f = context;
        this.g = cogwVar;
        this.h = fcsuVar;
        this.i = cqmpVar;
        this.j = cmumVar;
        this.k = cqsuVar;
        this.l = bbfkVar;
        this.m = cqmzVar;
        this.n = ainsVar;
        this.o = cpedVar;
        this.s = axwsVar;
        this.p = ckwwVar;
        this.q = apthVar;
        this.r = arwcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(String str, String str2, String str3, int i, String str4) {
        if (str != null) {
            return str;
        }
        if (true == TextUtils.isEmpty(str2)) {
            str2 = str3;
        }
        return String.format(str4, Integer.valueOf(i), str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long c(ln lnVar, MessagePartCoreData messagePartCoreData, String str) throws IOException {
        Uri uriT = messagePartCoreData.t();
        if (uriT == null) {
            cqca.f("Bugle", "Null otherPart uri");
            return 0L;
        }
        String strR = messagePartCoreData.R();
        strR.getClass();
        if (cqca.q("Bugle", 2)) {
            cqca.l("Bugle", "addPart attachmentUrl: ".concat(uriT.toString()));
        }
        long jA = this.m.a(uriT);
        d(lnVar, str, uriT, strR);
        return jA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void d(ln lnVar, String str, Uri uri, String str2) {
        lt ltVar = new lt();
        ltVar.e = uri;
        ltVar.h(str2.getBytes());
        e(ltVar, str);
        lnVar.d(ltVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void e(lt ltVar, String str) {
        ltVar.g(str.getBytes());
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            str = str.substring(0, iLastIndexOf);
        }
        ltVar.f(str.getBytes());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v12, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:281:0x087d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ceah a(Context context, MessageCoreData messageCoreData, int i) {
        List list;
        long j;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        ArrayList arrayList;
        int i6;
        int i7;
        MimeTypeMap mimeTypeMap;
        Iterator it;
        int i8;
        int i9;
        int i10;
        int i11;
        ceag ceagVar;
        StringBuilder sb;
        long jA;
        long jA2;
        int i12;
        int i13;
        String strAb;
        String str2;
        String str3;
        StringBuilder sb2;
        int i14;
        MessagePartCoreData messagePartCoreData;
        cqsu cqsuVar;
        String str4;
        long seconds;
        long jD;
        lt ltVar;
        double d2;
        List list2;
        long j2;
        ceag ceagVar2 = this;
        int iA = ceagVar2.i.a(i, messageCoreData.cX());
        cqca.c("Bugle", a.s(iA, i, "PduUtils: makePduBody subId=", " maxMessageSize="));
        ln lnVar = new ln();
        List listM = messageCoreData.M();
        if (((Boolean) cgwx.a.e()).booleanValue()) {
            Stream streamFilter = Collection.EL.stream(listM).filter(new Predicate() { // from class: ceaf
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
                public final boolean test(Object obj) {
                    cczi ccziVar = ceag.a;
                    return !((MessagePartCoreData) obj).bi();
                }
            });
            int i15 = ekgb.d;
            listM = (List) streamFilter.collect(ekcv.a);
        }
        cped cpedVar = ceagVar2.o;
        long j3 = iA;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (listM == null || j3 <= 0) {
            list = listM;
            j = 0;
            i2 = 1;
            i3 = 0;
        } else {
            long j4 = j3 - 2048;
            Iterator it2 = listM.iterator();
            j = 0;
            long j5 = 0;
            long j6 = 0;
            int i16 = 0;
            while (true) {
                i2 = 1;
                i3 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                MessagePartCoreData messagePartCoreData2 = (MessagePartCoreData) it2.next();
                if (messagePartCoreData2.aX()) {
                    list2 = listM;
                    Uri uriT = messagePartCoreData2.t();
                    if (uriT == null) {
                        ekrw ekrwVarJ = cped.a.j();
                        ekrwVarJ.X(eksq.a, "Bugle");
                        j2 = j4;
                        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/util/ImageAttachmentSizeCalculator", "calculateCurrentMessageSize", 130, "ImageAttachmentSizeCalculator.java")).q("Skipping part because contentUri is null.");
                    } else {
                        j2 = j4;
                        if (messagePartCoreData2.bj()) {
                            long jA3 = cpedVar.c.a(uriT);
                            if (((Boolean) ccze.B.e()).booleanValue()) {
                                jA3 = Math.max(((Integer) cped.b.e()).intValue(), jA3);
                            }
                            arrayList2.add(Long.valueOf(jA3));
                            arrayList3.add(true);
                            j6 += jA3;
                            i16++;
                        } else {
                            long jA4 = cpedVar.c.a(uriT);
                            j5 += jA4;
                            arrayList2.add(Long.valueOf(jA4));
                            arrayList3.add(false);
                        }
                    }
                } else {
                    list2 = listM;
                    j2 = j4;
                    long length = TextUtils.isEmpty(messagePartCoreData2.ab()) ? 0L : r6.length();
                    j5 += length;
                    arrayList2.add(Long.valueOf(length));
                    arrayList3.add(false);
                }
                listM = list2;
                j4 = j2;
            }
            list = listM;
            long j7 = j4;
            if (i16 != 0) {
                long j8 = j7 - j5;
                if (j8 <= 0) {
                    ekrw ekrwVarJ2 = cped.a.j();
                    ekrwVarJ2.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/util/ImageAttachmentSizeCalculator", "getPerImageSizeLimit", 82, "ImageAttachmentSizeCalculator.java")).q("ImageAttachmentSizeCalculator: Cannot resize images. All the non-resizable attachments filled up the allowed limit.");
                } else if (j6 > j8) {
                    long j9 = j8 / i16;
                    long j10 = 0;
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        long jLongValue = ((Long) arrayList2.get(i17)).longValue();
                        if (((Boolean) arrayList3.get(i17)).booleanValue() && jLongValue <= j9) {
                            j10 += jLongValue;
                            arrayList3.set(i17, false);
                            i16--;
                        }
                    }
                    long j11 = j8 - j10;
                    double dSqrt = 0.0d;
                    if (i16 == 0) {
                        double d3 = j11;
                        if (d3 < 0.0d) {
                            cqaz.o("Expected at least 0.0 but got " + d3);
                        }
                    } else {
                        Iterator it3 = list.iterator();
                        int i18 = 0;
                        while (it3.hasNext()) {
                            if (((MessagePartCoreData) it3.next()).bj() && ((Boolean) arrayList3.get(i18)).booleanValue()) {
                                dSqrt += Math.sqrt(((Long) arrayList2.get(i18)).longValue());
                            }
                            i18++;
                        }
                        Iterator it4 = list.iterator();
                        int i19 = 0;
                        while (it4.hasNext()) {
                            if (((MessagePartCoreData) it4.next()).bj() && ((Boolean) arrayList3.get(i19)).booleanValue()) {
                                d2 = dSqrt;
                                arrayList2.set(i19, Long.valueOf((long) ((Math.sqrt(((Long) arrayList2.get(i19)).longValue()) / d2) * j11)));
                            } else {
                                d2 = dSqrt;
                            }
                            i19++;
                            dSqrt = d2;
                        }
                    }
                }
            }
        }
        int iIntValue = messageCoreData.cX() ? ((Integer) a.e()).intValue() : ceagVar2.j.a(i).b.getInt("maxImageWidth", 640);
        int iIntValue2 = messageCoreData.cX() ? ((Integer) a.e()).intValue() : ceagVar2.j.a(i).b.getInt("maxImageHeight", 480);
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        StringBuilder sb3 = new StringBuilder();
        Iterator it5 = list.iterator();
        long jD2 = j;
        int i20 = i3;
        int i21 = i20;
        int i22 = i21;
        int i23 = i22;
        int i24 = i23;
        String strAs = null;
        while (it5.hasNext()) {
            MessagePartCoreData messagePartCoreData3 = (MessagePartCoreData) it5.next();
            if (messagePartCoreData3.aX()) {
                it = it5;
                String strR = messagePartCoreData3.R();
                String extensionFromMimeType = strR == null ? null : singleton.getExtensionFromMimeType(strR);
                Uri uriV = messagePartCoreData3.v();
                mimeTypeMap = singleton;
                Uri uriT2 = messagePartCoreData3.t();
                String strU = messagePartCoreData3.aW() ? messagePartCoreData3.U() : cqmr.d(uriV);
                if (TextUtils.isEmpty(strU)) {
                    strU = cqmr.d(uriT2);
                }
                i8 = i20;
                String str5 = strU;
                i9 = i21;
                if (le.n(strR, i3)) {
                    if (le.s(strR)) {
                        strAb = messagePartCoreData3.ab();
                        str3 = str5;
                        strR = "image/jpeg";
                        str2 = "jpg";
                    } else if ("image/heif".equals(strR)) {
                        strAb = strAs;
                        str2 = "jpg";
                        str3 = null;
                    } else {
                        if (uriT2 == null || !ceagVar2.k.l(strR, uriT2)) {
                            i12 = i2;
                            i13 = 0;
                        } else {
                            i13 = i2;
                            i12 = i13;
                        }
                        if (i12 == i13) {
                            strR = "image/gif";
                        }
                        if (TextUtils.isEmpty(extensionFromMimeType)) {
                            extensionFromMimeType = i12 != i13 ? "mp4" : "gif";
                        }
                        if (i9 != 0 || i13 == 0) {
                            strAb = strAs;
                            str2 = extensionFromMimeType;
                            str3 = str5;
                        } else {
                            strAb = strAs;
                            str2 = extensionFromMimeType;
                            str3 = str5;
                            i9 = 1;
                        }
                    }
                    String strB = b(str3, null, str2, i22, "image%06d.%s");
                    sb3.append(String.format(c, strB));
                    long jLongValue2 = ((Long) arrayList2.get(i22)).longValue();
                    Uri uriT3 = messagePartCoreData3.t();
                    if (uriT3 == null) {
                        cqca.h("Bugle", new Exception(), "addPicturePart has null uri");
                        arrayList = arrayList2;
                        i6 = iIntValue;
                        i7 = iIntValue2;
                        sb2 = sb3;
                        messagePartCoreData = messagePartCoreData3;
                        i14 = i22;
                        jD = j;
                    } else {
                        if (le.j(strR) && messagePartCoreData3.K() == elha.GIF_CHOOSER) {
                            final Uri uriV2 = messagePartCoreData3.v();
                            Uri uriT4 = messagePartCoreData3.t();
                            if (uriV2 == null || uriT4 == null) {
                                arrayList = arrayList2;
                                sb2 = sb3;
                                i14 = i22;
                            } else {
                                arrayList = arrayList2;
                                cqoj cqojVar = (cqoj) ceagVar2.h.b();
                                eieu eieuVarK = eiiy.k("GifDatabaseOperations#updateRecentGifs");
                                try {
                                    cqaz.h();
                                    String[] strArr = btfy.a;
                                    btfv btfvVar = new btfv();
                                    sb2 = sb3;
                                    btfvVar.ap("updateRecentGifs");
                                    ContentValues contentValues = btfvVar.a;
                                    i14 = i22;
                                    contentValues.put("content_uri", uriT4.toString());
                                    contentValues.put("last_used_timestamp", Long.valueOf(cqojVar.b.f().toEpochMilli()));
                                    btfvVar.af(new btfw((btfx) new Function() { // from class: cqof
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj) {
                                            btfx btfxVar = (btfx) obj;
                                            btfxVar.b(uriV2);
                                            return btfxVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }.apply(new btfx())));
                                    btfvVar.b().e();
                                    eieuVarK.close();
                                } finally {
                                }
                            }
                        } else {
                            arrayList = arrayList2;
                            sb2 = sb3;
                            i14 = i22;
                            if (messagePartCoreData3.bf()) {
                                axws axwsVar = ceagVar2.s;
                                Context context2 = (Context) axwsVar.a.b();
                                context2.getClass();
                                ((cqmr) axwsVar.c.b()).getClass();
                                cogw cogwVar = (cogw) axwsVar.d.b();
                                cogwVar.getClass();
                                messagePartCoreData3.getClass();
                                new ProcessExpressiveStickerAttachmentAction(context2, axwsVar.b, cogwVar, messagePartCoreData3).x(125, j);
                            }
                        }
                        int iC = messagePartCoreData3.c();
                        int iB = messagePartCoreData3.b();
                        boolean z = iB > iC;
                        boolean z2 = iIntValue2 > iIntValue;
                        int i25 = z != z2 ? iIntValue : iIntValue2;
                        int i26 = z != z2 ? iIntValue2 : iIntValue;
                        cqsu cqsuVar2 = ceagVar2.k;
                        int iB2 = cqsuVar2.b(uriT3, strR);
                        i6 = iIntValue;
                        i7 = iIntValue2;
                        long jA5 = ceagVar2.m.a(uriT3);
                        if (jA5 <= 0) {
                            cqca.h("Bugle", new Exception(), "Can't get image");
                            messagePartCoreData = messagePartCoreData3;
                            jD = 0;
                        } else {
                            String str6 = strR;
                            if (cqca.q("Bugle", 2)) {
                                cqsuVar = cqsuVar2;
                                StringBuilder sb4 = new StringBuilder("addPicturePart size: ");
                                sb4.append(jA5);
                                messagePartCoreData = messagePartCoreData3;
                                sb4.append(" width: ");
                                sb4.append(iC);
                                sb4.append(" widthLimit: ");
                                sb4.append(i26);
                                sb4.append(" height: ");
                                sb4.append(iB);
                                sb4.append(" heightLimit: ");
                                sb4.append(i25);
                                cqca.l("Bugle", sb4.toString());
                            } else {
                                messagePartCoreData = messagePartCoreData3;
                                cqsuVar = cqsuVar2;
                            }
                            long jM = messagePartCoreData.m();
                            if (jM == -1) {
                                str4 = "addPicturePart size: ";
                                seconds = -1;
                            } else {
                                str4 = "addPicturePart size: ";
                                seconds = TimeUnit.MILLISECONDS.toSeconds(ceagVar2.g.f().toEpochMilli()) - jM;
                            }
                            ains ainsVar = ceagVar2.n;
                            ainsVar.e("Bugle.Media.Attachment.Image.Age", (int) Math.min(2147483647L, seconds));
                            ainsVar.g("Bugle.Media.Attachment.Image.OriginalSize", jA5);
                            String strR2 = messagePartCoreData.R();
                            if (messagePartCoreData.bp() && ((((Boolean) ccze.B.e()).booleanValue() && !"image/png".equals(strR2)) || jA5 > jLongValue2 || iC > i26 || iB > i25 || (!(iB2 == 0 || iB2 == 1) || "image/heif".equals(strR2)))) {
                                lt ltVar2 = new lt();
                                byte[] bArrO = cqsuVar.o(iC, iB, iC, iB, jLongValue2, uriT3, str6);
                                cqsu cqsuVar3 = cqsuVar;
                                if (bArrO == null) {
                                    if (cqca.q("Bugle", 2)) {
                                        cqca.l("Bugle", "Resize image failed.");
                                    }
                                    ltVar2 = null;
                                } else {
                                    ltVar2.i(bArrO);
                                    ltVar2.e = uriT3;
                                    ltVar2.h((true != cqsuVar3.l(str6, uriT3) ? "image/jpeg" : "image/gif").getBytes());
                                }
                                if (ltVar2 == null) {
                                    cqca.f("Bugle", "Can't resize image: not enough memory?");
                                    throw new cqbh(null);
                                }
                                jD = ltVar2.f != null ? r0.d() : 0L;
                                ltVar = ltVar2;
                            } else {
                                if (cqca.q("Bugle", 2)) {
                                    cqca.l("Bugle", "addPicturePart - already sized");
                                }
                                ltVar = new lt();
                                ltVar.e = uriT3;
                                ltVar.h(str6.getBytes());
                                jD = jA5;
                            }
                            e(ltVar, strB);
                            lnVar.d(ltVar);
                            if (cqca.q("Bugle", 2)) {
                                cqca.l("Bugle", a.u(jD, str4));
                            }
                        }
                    }
                    jD2 += jD;
                    ceagVar = this;
                    strAs = strAb;
                    sb = sb2;
                    i10 = i14;
                    messagePartCoreData3 = messagePartCoreData;
                } else {
                    arrayList = arrayList2;
                    i6 = iIntValue;
                    i7 = iIntValue2;
                    StringBuilder sb5 = sb3;
                    int i27 = i22;
                    if (le.z(strR)) {
                        cqaz.i(messagePartCoreData3.w());
                        cqaz.b(bvdt.SUCCEEDED, messagePartCoreData3.H());
                        i10 = i27;
                        String strB2 = b(str5, cqmt.c(extensionFromMimeType), "mp4", i10, "video%06d.%s");
                        Uri uriT5 = messagePartCoreData3.t();
                        if (uriT5 == null) {
                            cqca.h("Bugle", new Exception(), "Null videoPart uri");
                            jA2 = 0;
                            ceagVar = this;
                        } else {
                            String strR3 = messagePartCoreData3.R();
                            if (cqca.q("Bugle", 2)) {
                                cqca.l("Bugle", "addPart attachmentUrl: ".concat(uriT5.toString()));
                            }
                            if (true == TextUtils.isEmpty(strR3)) {
                                strR3 = "video/3gpp2";
                            }
                            d(lnVar, strB2, uriT5, strR3);
                            ceagVar = this;
                            jA2 = ceagVar.m.a(uriT5);
                        }
                        jD2 += jA2;
                        messagePartCoreData3 = messagePartCoreData3;
                        sb = sb5;
                        sb.append(String.format("<par dur=\"%2$dms\"><video src=\"%1$s\" dur=\"%2$dms\" region=\"Image\" /></par>", strB2, Long.valueOf(ceagVar.l.a(context, messagePartCoreData3, b))));
                    } else {
                        ceagVar = this;
                        sb = sb5;
                        i10 = i27;
                        messagePartCoreData3 = messagePartCoreData3;
                        if (le.y(strR)) {
                            String strB3 = b(str5, extensionFromMimeType, "vcf", i10, "contact%06d.%s");
                            Uri uriT6 = messagePartCoreData3.t();
                            if (uriT6 == null) {
                                cqca.h("Bugle", new Exception(), "Null vcard uri");
                                jA = 0;
                                j = 0;
                            } else {
                                String strR4 = messagePartCoreData3.R();
                                strR4.getClass();
                                jA = ceagVar.m.a(uriT6);
                                j = 0;
                                if (jA <= 0) {
                                    cqca.h("Bugle", new Exception(), "Can't get vcard");
                                    jA = 0;
                                } else {
                                    d(lnVar, strB3, uriT6, strR4);
                                    if (cqca.q("Bugle", 2)) {
                                        cqca.l("Bugle", a.u(jA, "addVCardPart size: "));
                                    }
                                }
                            }
                            jD2 += jA;
                            sb.append(String.format(e, strB3));
                        } else {
                            String str7 = extensionFromMimeType;
                            j = 0;
                            if (le.f(strR)) {
                                String strB4 = b(str5, str7, "amr", i10, "recording%06d.%s");
                                jD2 += ceagVar.c(lnVar, messagePartCoreData3, strB4);
                                long jA6 = ceagVar.l.a(context, messagePartCoreData3, -1L);
                                cqaz.k(jA6 != -1);
                                sb.append(String.format(Locale.US, "<par dur=\"%2$dms\"><audio src=\"%1$s\" dur=\"%2$dms\" /></par>", strB4, Long.valueOf(jA6)));
                            } else if (le.s(strR)) {
                                strAs = messagePartCoreData3.ab();
                                i11 = 1;
                            } else {
                                String strB5 = b(str5, str7, "dat", i10, "other%06d.%s");
                                jD2 += ceagVar.c(lnVar, messagePartCoreData3, strB5);
                                i11 = 1;
                                sb.append(String.format(e, strB5));
                                i24 = 1;
                            }
                        }
                        i11 = 1;
                        i24 = 1;
                    }
                }
                i11 = 1;
                j = 0;
                i23 = 1;
            } else {
                arrayList = arrayList2;
                i6 = iIntValue;
                i7 = iIntValue2;
                mimeTypeMap = singleton;
                it = it5;
                i8 = i20;
                i9 = i21;
                i10 = i22;
                i11 = i2;
                ceagVar = ceagVar2;
                sb = sb3;
            }
            i20 = ((TextUtils.isEmpty(messagePartCoreData3.ab()) ? 1 : 0) ^ i11) | i8;
            i22 = i10 + 1;
            sb3 = sb;
            ceagVar2 = ceagVar;
            it5 = it;
            i21 = i9;
            singleton = mimeTypeMap;
            arrayList2 = arrayList;
            iIntValue = i6;
            iIntValue2 = i7;
            i2 = 1;
            i3 = 0;
        }
        ceag ceagVar3 = ceagVar2;
        StringBuilder sb6 = sb3;
        int i28 = i20;
        int i29 = i22;
        if (i21 != 0) {
            cqoj cqojVar2 = (cqoj) ceagVar3.h.b();
            cqaz.h();
            for (btei bteiVar : (List) cqojVar2.c.c("GifDatabaseOperations#cleanUpRecentGifs", new ejxr() { // from class: cqoi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    String[] strArr2 = btfy.a;
                    btft btftVar = new btft(btfy.a);
                    btftVar.A("cleanUpRecentGifs");
                    btftVar.c(new btfq(btfy.b.g, true));
                    btfc btfcVar = (btfc) btftVar.b().p();
                    try {
                        ArrayList<btei> arrayList4 = new ArrayList();
                        for (int count = btfcVar.getCount() - 20; btfcVar.moveToNext() && count > 0; count--) {
                            arrayList4.add((btei) btfcVar.cQ());
                        }
                        for (final btei bteiVar2 : arrayList4) {
                            btfm btfmVar = new btfm();
                            btfmVar.f("cleanUpRecentGifs");
                            btfmVar.a(new Function() { // from class: cqod
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    btfx btfxVar = (btfx) obj;
                                    btfxVar.b(bteiVar2.m());
                                    return btfxVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            btfmVar.d();
                        }
                        btfcVar.close();
                        return arrayList4;
                    } catch (Throwable th) {
                        try {
                            btfcVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            })) {
                if (bteiVar.k() != null) {
                    File fileH = bxlf.h(bteiVar.k(), ceagVar3.f);
                    if (fileH.exists() && !fileH.delete()) {
                        cqca.l("Bugle", "failed to delete recent gif file: ".concat(String.valueOf(fileH.getAbsolutePath())));
                    }
                }
            }
        }
        if (((Boolean) cgwx.a.e()).booleanValue() && messageCoreData.R() != null && !((Boolean) cgwx.b.e()).booleanValue()) {
            strAs = messageCoreData.aE();
            i28 = 1;
        }
        if (ceagVar3.q.a() && messageCoreData.cX() && messageCoreData.c() == 1 && ((MessagePartCoreData) messageCoreData.M().get(0)).bj()) {
            String strA = cdyv.a(messageCoreData.ac());
            if (!TextUtils.isEmpty(strA)) {
                strAs = strA;
                i4 = 1;
            }
        } else {
            i4 = i28;
        }
        if (i4 != 0) {
            String strB6 = b(null, null, "txt", i29, "text%06d.%s");
            if (TextUtils.isEmpty(strAs)) {
                strAs = (!ceagVar3.r.a() || TextUtils.isEmpty(messageCoreData.az())) ? messageCoreData.as() : messageCoreData.az();
            }
            if (strAs != null) {
                lt ltVar3 = new lt();
                ltVar3.d(106);
                ltVar3.h("text/plain".getBytes());
                e(ltVar3, strB6);
                ltVar3.i(strAs.getBytes(StandardCharsets.UTF_8));
                lnVar.d(ltVar3);
                jD2 += ltVar3.f != null ? r3.d() : 0;
                sb6.append(String.format(d, strB6));
            }
        }
        long j12 = jD2;
        ckww ckwwVar = ceagVar3.p;
        if (((Boolean) ckwu.a.e()).booleanValue()) {
            embx embxVarA = ckwwVar.a.a(i);
            Locale locale = Locale.US;
            elpy elpyVar = embxVarA.c;
            if (elpyVar == null) {
                elpyVar = elpy.a;
            }
            Integer numValueOf = Integer.valueOf(elpyVar.c);
            elpy elpyVar2 = embxVarA.c;
            if (elpyVar2 == null) {
                elpyVar2 = elpy.a;
            }
            i5 = 1;
            str = String.format(locale, "smil_%03d_%03d_%d_%s_", numValueOf, Integer.valueOf(elpyVar2.d), Integer.valueOf(embxVarA.d), ejxq.b("X", embxVarA.e));
        } else {
            str = "smil";
            i5 = 1;
        }
        String str8 = i23 != 0 ? i5 != i4 ? "<smil><head><layout><root-layout/><region id=\"Image\" fit=\"meet\" top=\"0\" left=\"0\" height=\"100%%\" width=\"100%%\"/></layout></head><body>%s</body></smil>" : "<smil><head><layout><root-layout/><region id=\"Image\" fit=\"meet\" top=\"0\" left=\"0\" height=\"80%%\" width=\"100%%\"/><region id=\"Text\" top=\"80%%\" left=\"0\" height=\"20%%\" width=\"100%%\"/></layout></head><body>%s</body></smil>" : (i24 == 0 || i5 == i4) ? "<smil><head><layout><root-layout/><region id=\"Text\" top=\"0\" left=\"0\" height=\"100%%\" width=\"100%%\"/></layout></head><body>%s</body></smil>" : "<smil><head><layout><root-layout/></layout></head><body>%s</body></smil>";
        String string = sb6.toString();
        lt ltVar4 = new lt();
        ltVar4.f(str.getBytes());
        ltVar4.g(String.valueOf(str).concat(".xml").getBytes());
        ltVar4.h("application/smil".getBytes());
        ltVar4.i(String.format(str8, string).getBytes());
        lnVar.c(ltVar4);
        ceah ceahVar = new ceah();
        ceahVar.b = lnVar;
        ceahVar.a = j12;
        return ceahVar;
    }
}
