package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.util.Size;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory;
import j$.time.Duration;
import j$.time.Instant;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqyh implements cqxx {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/media/video/transformer/TranscoderImpl");
    public final egpm b;
    public final cogw c;
    public final cqxn d;
    private final fdjx e;
    private final cqxw f;
    private final cqmz g;
    private final fcsu h;
    private final cqyj i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqyh(Context context, egpm egpmVar, fdjx fdjxVar, cqxw cqxwVar, cogw cogwVar, cqmz cqmzVar, cqui cquiVar, cqxn cqxnVar, cqyj cqyjVar, fcsu fcsuVar) {
        context.getClass();
        egpmVar.getClass();
        fdjxVar.getClass();
        cogwVar.getClass();
        cqmzVar.getClass();
        cquiVar.getClass();
        cqxnVar.getClass();
        fcsuVar.getClass();
        this.b = egpmVar;
        this.e = fdjxVar;
        this.f = cqxwVar;
        this.c = cogwVar;
        this.g = cqmzVar;
        this.d = cqxnVar;
        this.i = cqyjVar;
        this.h = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.cqxx
    public final eiju a(cqwt cqwtVar) throws IOException {
        eieu eieuVarA = eiiy.a("Transformer.transcode");
        try {
            fdjx fdjxVar = this.e;
            fcyi fcyiVar = fcyi.a;
            eiju eijuVarG = eiju.g(fdxs.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new cqxy(null, this, cqwtVar)));
            eieuVarA.b(eijuVarG);
            fczl.a(eieuVarA, null);
            eijuVarG.getClass();
            return eijuVarG;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Duration b(long j) {
        return Duration.between(Instant.ofEpochMilli(j), Instant.ofEpochMilli(this.c.a()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cqwt cqwtVar, fcxy fcxyVar) {
        cqxz cqxzVar;
        String str;
        String str2;
        long jA;
        String str3;
        cqwt cqwtVar2;
        String str4;
        String str5;
        long j;
        String str6;
        cqxm e;
        Object obj;
        Duration duration;
        String str7;
        String str8;
        String str9;
        String str10;
        long j2;
        long jLongValue;
        cqwt cqwtVar3;
        String str11;
        long j3;
        Object objA;
        long j4;
        String str12;
        Object obj2;
        Duration duration2;
        cqwt cqwtVar4;
        Size size;
        Size size2;
        String str13;
        int i;
        fcti fctiVar;
        boolean z;
        obx obxVar;
        List listB;
        if (fcxyVar instanceof cqxz) {
            cqxzVar = (cqxz) fcxyVar;
            int i2 = cqxzVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cqxzVar.f = i2 - Integer.MIN_VALUE;
            } else {
                cqxzVar = new cqxz(this, fcxyVar);
            }
        }
        Object objA2 = cqxzVar.d;
        fcyl fcylVar = fcyl.a;
        int i3 = cqxzVar.f;
        try {
            try {
                try {
                    if (i3 == 0) {
                        str = "com/google/android/apps/messaging/shared/util/media/video/transformer/TranscoderImpl";
                        fctl.b(objA2);
                        cqwk cqwkVar = (cqwk) cqwtVar;
                        Uri uri = cqwkVar.a;
                        cogw cogwVar = this.c;
                        cqxn cqxnVar = this.d;
                        cqmz cqmzVar = this.g;
                        str2 = "transcodeAsync";
                        jA = cogwVar.a();
                        str3 = "TranscoderImpl.kt";
                        cqxnVar.g((int) cqmzVar.a(uri));
                        cqxnVar.j((int) cqwkVar.c);
                        cqxnVar.n(cqwkVar.g);
                        try {
                            cqxw cqxwVar = this.f;
                            cqxzVar.h = (cqwk) cqwtVar;
                            cqxzVar.a = uri;
                            cqxzVar.b = jA;
                            cqxzVar.f = 1;
                            objA2 = cqxwVar.a(uri, cqxzVar);
                            if (objA2 != fcylVar) {
                                cqwtVar2 = cqwtVar;
                                obj = uri;
                            }
                            return fcylVar;
                        } catch (cqxm e2) {
                            e = e2;
                            str4 = str;
                            str6 = str2;
                            str5 = str3;
                            j = jA;
                            ekrw ekrwVarI = a.i();
                            ekrwVarI.X(eksq.a, "BugleTranscoding");
                            ((ekrd) ((ekrd) ekrwVarI).g(e).h(str4, str6, 104, str5)).q("Transcoder failed with invalid input duration.");
                            cqxn cqxnVar2 = this.d;
                            cqxnVar2.p(2);
                            cqxnVar2.r(8);
                            cqxnVar2.k(b(j));
                            cqxnVar2.b();
                            return new Long(-1L);
                        }
                    }
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            fctl.b(objA2);
                            return objA2;
                        }
                        j3 = cqxzVar.c;
                        j4 = cqxzVar.b;
                        Duration duration3 = cqxzVar.g;
                        Object obj3 = cqxzVar.a;
                        cqwk cqwkVar2 = cqxzVar.h;
                        fctl.b(objA2);
                        str12 = "com/google/android/apps/messaging/shared/util/media/video/transformer/TranscoderImpl";
                        cqwtVar4 = cqwkVar2;
                        str2 = "transcodeAsync";
                        str11 = "TranscoderImpl.kt";
                        obj2 = obj3;
                        duration2 = duration3;
                        objA = objA2;
                        objA.getClass();
                        size = (Size) objA;
                        if (size.getWidth() > 0 || size.getHeight() <= 0) {
                            ekrw ekrwVarI2 = a.i();
                            ekrwVarI2.X(eksq.a, "BugleTranscoding");
                            ((ekrd) ((ekrd) ekrwVarI2).g(new cqxm("Invalid input resolution")).h(str12, str2, 143, str11)).u("Transcoder failed with invalid width %s and height %s.", size.getWidth(), size.getHeight());
                            cqxn cqxnVar3 = this.d;
                            cqxnVar3.p(2);
                            cqxnVar3.r(11);
                            cqxnVar3.k(b(j4));
                            cqxnVar3.b();
                            return new Long(-1L);
                        }
                        Object objE = bxmw.e.e();
                        objE.getClass();
                        int iIntValue = ((Number) objE).intValue();
                        int width = size.getWidth();
                        int height = size.getHeight();
                        String str14 = str12;
                        double d = width;
                        double d2 = height;
                        if (width <= iIntValue || height <= iIntValue) {
                            size2 = new Size(width, height);
                        } else {
                            double d3 = d / d2;
                            size2 = width >= height ? new Size((int) (iIntValue * d3), iIntValue) : new Size(iIntValue, (int) (iIntValue / d3));
                        }
                        cqwk cqwkVar3 = (cqwk) cqwtVar4;
                        cqxzVar.h = cqwkVar3;
                        cqxzVar.a = obj2;
                        cqxzVar.g = duration2;
                        cqxzVar.b = j4;
                        cqxzVar.c = j3;
                        cqxzVar.f = 3;
                        Duration duration4 = duration2;
                        fdiu fdiuVar = new fdiu(fcym.c(cqxzVar), 1);
                        fdiuVar.B();
                        ekrg ekrgVar = a;
                        ekrw ekrwVarH = ekrgVar.h();
                        ekrz ekrzVar = eksq.a;
                        ekrwVarH.X(ekrzVar, "BugleTranscoding");
                        cqwt cqwtVar5 = cqwtVar4;
                        String str15 = str2;
                        String str16 = str11;
                        Object obj4 = obj2;
                        ((ekrd) ekrwVarH.h(str14, str15, 161, str16)).J("transformer started, durationMs: %s, width: %s, height: %s, size limit bytes: %s.", new Long(duration4.toMillis()), new Integer(size.getWidth()), new Integer(size.getHeight()), new Long(cqwkVar3.c));
                        cqyg cqygVar = new cqyg(fdiuVar, this, j4);
                        cqyj cqyjVar = this.i;
                        int i4 = (int) j3;
                        String str17 = cqwkVar3.h;
                        if (str17 == null) {
                            str17 = "video/avc";
                        }
                        Context context = cqyjVar.a;
                        obm obmVar = new obm(context);
                        Size size3 = size2;
                        String strA = cqyjVar.a(str17);
                        if (fdbq.f(strA, "video/avc")) {
                            i = -1;
                            str13 = str14;
                            fctiVar = new fcti(bxmw.h.e(), bxmw.i.e());
                        } else {
                            str13 = str14;
                            i = -1;
                            fctiVar = fdbq.f(strA, "video/hevc") ? new fcti(bxmw.j.e(), bxmw.k.e()) : new fcti(-1, -1);
                        }
                        Object obj5 = fctiVar.b;
                        Integer num = (Integer) fctiVar.a;
                        Integer num2 = (Integer) obj5;
                        oev oevVar = new oev();
                        oevVar.a = i4;
                        num.getClass();
                        int iIntValue2 = num.intValue();
                        num2.getClass();
                        oevVar.b(iIntValue2, num2.intValue());
                        obmVar.c = oevVar.a();
                        obq obqVar = new obq(obmVar);
                        ekgb ekgbVar = oed.a;
                        Context applicationContext = context.getApplicationContext();
                        long j5 = oeg.a;
                        int i5 = ekgb.d;
                        ekgb ekgbVar2 = ekoe.a;
                        oba obaVar = new oba();
                        DefaultVideoFrameProcessor$Factory defaultVideoFrameProcessor$FactoryBuild = new DefaultVideoFrameProcessor$Factory.Builder().build();
                        new obm(applicationContext);
                        obr obrVar = new obr();
                        Looper looperG = mgb.G();
                        maj majVar = maj.a;
                        mej mejVar = mej.a;
                        mfc mfcVar = new mfc(looperG, mejVar, new mfa() { // from class: oec
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.mfa
                            public final void a(Object obj6, mar marVar) {
                                ekgb ekgbVar3 = oed.a;
                            }
                        });
                        if (Build.VERSION.SDK_INT >= 35) {
                            obxVar = new obx(context);
                            z = true;
                        } else {
                            z = false;
                            obxVar = null;
                        }
                        egpm egpmVar = cqyjVar.b;
                        ekgb ekgbVar3 = oed.a;
                        Looper looper = egpmVar.getLooper();
                        mfc mfcVarA = mfcVar.a(looper, new mfa() { // from class: oeb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.mfa
                            public final void a(Object obj6, mar marVar) {
                                ekgb ekgbVar4 = oed.a;
                            }
                        });
                        String strF = mbw.f(cqyjVar.a(str17));
                        mee.b(mbw.l(strF), "Not a video MIME type: ".concat(String.valueOf(strF)));
                        mfcVarA.b(cqygVar);
                        odw odwVar = new odw();
                        if (strF != null) {
                            odwVar.c(strF);
                        }
                        odx odxVarA = odwVar.a();
                        String str18 = odxVarA.b;
                        if (str18 != null) {
                            oed.a(str18, obrVar);
                        }
                        String str19 = odxVarA.c;
                        if (str19 != null) {
                            oed.a(str19, obrVar);
                        }
                        cqyk cqykVar = new cqyk(new oeg(applicationContext, odxVarA, ekgbVar3, z, j5, mfcVarA, obaVar, defaultVideoFrameProcessor$FactoryBuild, obqVar, obrVar, looper, majVar, mejVar, obxVar));
                        fdiuVar.d(new cqyb(this, j4, cqykVar));
                        mbo mboVarA = mbo.a((Uri) obj4);
                        fcvo fcvoVar = fcvo.a;
                        int width2 = size3.getWidth();
                        int height2 = size3.getHeight();
                        mnm mnmVar = new mnm(i, height2, -1.0f, 9729);
                        ekrw ekrwVarH2 = ekrgVar.h();
                        ekrwVarH2.X(ekrzVar, "BugleTranscoding");
                        ekrd ekrdVar = (ekrd) ekrwVarH2.h(str13, "createVideoEffects$third_party_java_src_android_app_bugle_shared_java_com_google_android_apps_messaging_shared_util_media_video_transformer_transcoder_impl_AUTO_DEPS_ORIGINAL", 275, str16);
                        fcsu fcsuVar = this.h;
                        Object objB = fcsuVar.b();
                        objB.getClass();
                        ekrdVar.s("videoEncodingEffect: %s", ((Number) objB).longValue());
                        int iLongValue = (int) ((Number) fcsuVar.b()).longValue();
                        if (iLongValue == cqyi.a(2)) {
                            listB = fcva.b(mnmVar);
                        } else if (iLongValue == cqyi.a(3)) {
                            mme[] mmeVarArr = new mme[2];
                            mee.a(width2 > 0);
                            mee.a(height2 > 0);
                            mmeVarArr[0] = new mmr(width2, height2);
                            mmeVarArr[1] = mnmVar;
                            listB = fcva.g(mmeVarArr);
                        } else if (iLongValue == cqyi.a(4)) {
                            mee.a(true);
                            listB = fcva.b(new mnm(mnmVar.a, mnmVar.b, mnmVar.c, 9987));
                        } else {
                            listB = fcva.b(mnmVar);
                        }
                        oca ocaVar = new oca(fcvoVar, listB);
                        mbl mblVar = mboVarA.b;
                        this.b.post(new cqyd(new obt(mboVarA, false, mblVar == null ? -9223372036854775807L : mgb.w(mblVar.i), ocaVar), cqykVar, cqwtVar5, fdiuVar, this, j4));
                        Object objM = fdiuVar.m();
                        return objM == fcylVar ? fcylVar : objM;
                    }
                    str = "com/google/android/apps/messaging/shared/util/media/video/transformer/TranscoderImpl";
                    j = cqxzVar.b;
                    Object obj6 = cqxzVar.a;
                    cqwtVar2 = cqxzVar.h;
                    try {
                        fctl.b(objA2);
                        str2 = "transcodeAsync";
                        str3 = "TranscoderImpl.kt";
                        jA = j;
                        obj = obj6;
                    } catch (cqxm e3) {
                        e = e3;
                        str4 = str;
                        str5 = "TranscoderImpl.kt";
                        str6 = "transcodeAsync";
                        ekrw ekrwVarI3 = a.i();
                        ekrwVarI3.X(eksq.a, "BugleTranscoding");
                        ((ekrd) ((ekrd) ekrwVarI3).g(e).h(str4, str6, 104, str5)).q("Transcoder failed with invalid input duration.");
                        cqxn cqxnVar22 = this.d;
                        cqxnVar22.p(2);
                        cqxnVar22.r(8);
                        cqxnVar22.k(b(j));
                        cqxnVar22.b();
                        return new Long(-1L);
                    }
                    double millis = (j2 * 8) / (duration.toMillis() / TimeUnit.SECONDS.toMillis(1L));
                    long j6 = (long) millis;
                    if (j6 <= ((Number) bxmw.l.e()).longValue()) {
                        str7 = str;
                        str8 = str2;
                        str9 = str11;
                        try {
                            throw new cqxm("Target bitrate too low: " + millis);
                        } catch (cqxm e4) {
                            e = e4;
                            ekrw ekrwVarI4 = a.i();
                            ekrwVarI4.X(eksq.a, "BugleTranscoding");
                            ((ekrd) ((ekrd) ekrwVarI4).g(e).h(str7, str8, 123, str9)).q("Transcoder failed with too low target bitrate.");
                            cqxn cqxnVar4 = this.d;
                            cqxnVar4.p(2);
                            cqxnVar4.r(3);
                            cqxnVar4.k(b(jA));
                            cqxnVar4.b();
                            return new Long(-1L);
                        }
                    }
                    j3 = j6 >= jLongValue ? jLongValue : j6;
                    this.d.i((int) j3);
                    cqxw cqxwVar2 = this.f;
                    obj.getClass();
                    cqxzVar.h = (cqwk) cqwtVar3;
                    cqxzVar.a = obj;
                    cqxzVar.g = duration;
                    cqxzVar.b = jA;
                    cqxzVar.c = j3;
                    cqxzVar.f = 2;
                    objA = fdin.a(eicg.a(cqxwVar2.a), new cqxt(null, cqxwVar2, (Uri) obj), cqxzVar);
                    if (objA != fcylVar) {
                        j4 = jA;
                        str12 = str;
                        obj2 = obj;
                        duration2 = duration;
                        cqwtVar4 = cqwtVar3;
                        objA.getClass();
                        size = (Size) objA;
                        if (size.getWidth() > 0) {
                        }
                        ekrw ekrwVarI22 = a.i();
                        ekrwVarI22.X(eksq.a, "BugleTranscoding");
                        ((ekrd) ((ekrd) ekrwVarI22).g(new cqxm("Invalid input resolution")).h(str12, str2, 143, str11)).u("Transcoder failed with invalid width %s and height %s.", size.getWidth(), size.getHeight());
                        cqxn cqxnVar32 = this.d;
                        cqxnVar32.p(2);
                        cqxnVar32.r(11);
                        cqxnVar32.k(b(j4));
                        cqxnVar32.b();
                        return new Long(-1L);
                    }
                    return fcylVar;
                } catch (cqxm e5) {
                    e = e5;
                    str7 = str;
                    str8 = str2;
                    str9 = str11;
                }
                j2 = ((cqwk) cqwtVar2).c;
                Object objE2 = bxmw.f.e();
                objE2.getClass();
                jLongValue = ((Number) objE2).longValue();
                duration.getClass();
                cqwtVar3 = cqwtVar2;
                str11 = str10;
            } catch (cqxm e6) {
                e = e6;
                str7 = str;
                str8 = str2;
                str9 = str10;
            }
            str10 = str3;
        } catch (cqxm e7) {
            e = e7;
            str7 = str;
            str8 = str2;
            str9 = str3;
        }
        duration = (Duration) objA2;
        this.d.f(duration);
    }
}
