package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.system.ErrnoException;
import com.google.android.gms.feedback.FileTeleporter;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqbu implements cdfg {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider");
    private static final cczi b = cdag.e(cdag.b, "listnr_feedback_log_data_size", 7340032);
    private final Context c;
    private final cqpz d;
    private final cqnl e;
    private final eosc f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqbu(Context context, cqpz cqpzVar, cqnl cqnlVar, eosc eoscVar) {
        this.c = context;
        this.d = cqpzVar;
        this.e = cqnlVar;
        this.f = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final /* synthetic */ eiju b() {
        return cdfd.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d7  */
    @Override // defpackage.cdfg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju c() throws IOException, ErrnoException {
        byte[] bArrS;
        byte[] bArrX;
        final ArrayList arrayList = new ArrayList();
        byte[] bArr = null;
        try {
            Context context = this.c;
            cqpz cqpzVar = this.d;
            cqcb cqcbVar = cqcb.BUGLE;
            ekrg ekrgVar = cqca.a;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            PrintWriter printWriter = new PrintWriter((OutputStream) byteArrayOutputStream, true);
            cqca.e(context, cqpzVar, printWriter, cqcbVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            printWriter.close();
            bArrS = cqca.s(byteArray, 5120);
        } catch (IOException e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider", "getLogUtilLogFile", 138, "LogFeedbackDataProvider.java")).t("Failed to include %s in user feedback.", "Messages log");
            bArrS = null;
        }
        if (bArrS == null || bArrS.length <= 0) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider", "providePsbdData", 86, "LogFeedbackDataProvider.java")).t("No %s attached to feedback.", "Messages log");
        } else {
            arrayList.add(new FileTeleporter(bArrS, "Messages log"));
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider", "providePsbdData", 84, "LogFeedbackDataProvider.java")).t("%s attached to feedback.", "Messages log");
        }
        try {
            String str = dhja.a;
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            PrintWriter printWriter2 = new PrintWriter((OutputStream) byteArrayOutputStream2, true);
            dhja.f(printWriter2);
            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
            printWriter2.close();
            bArrX = dhja.x(byteArray2, 5120);
        } catch (IOException e2) {
            ekrw ekrwVarJ3 = a.j();
            ekrwVarJ3.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ3).g(e2)).h("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider", "getCsLibLogFile", (char) 155, "LogFeedbackDataProvider.java")).q("Failed to include Carrier Services logs in user feedback.");
        }
        if (bArrX != null) {
            if (bArrX.length <= 0) {
                bArrX = null;
            }
        }
        if (bArrX == null || bArrX.length <= 0) {
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider", "providePsbdData", 94, "LogFeedbackDataProvider.java")).t("No %s attached to feedback.", "Carrier Services log");
        } else {
            arrayList.add(new FileTeleporter(bArrX, "Carrier Services log"));
            ekrw ekrwVarJ4 = a.j();
            ekrwVarJ4.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ4).h("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider", "providePsbdData", 92, "LogFeedbackDataProvider.java")).t("%s attached to feedback.", "Carrier Services log");
        }
        Context context2 = this.c;
        try {
            Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.ims.providers.carrierserviceslogprovider").appendPath("persistent_logs").build();
            AssetFileDescriptor assetFileDescriptorA = ebsv.a(context2, uriBuild, "r", ebsu.a("com.google.android.ims"));
            if (assetFileDescriptorA == null) {
                ekrw ekrwVarJ5 = a.j();
                ekrwVarJ5.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ekrwVarJ5).h("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider", "getCsApkLogFile", 177, "LogFeedbackDataProvider.java")).t("Could not access CS APK log file, null file descriptor for URI %s", uriBuild);
            } else {
                try {
                    AssetFileDescriptor.AutoCloseInputStream autoCloseInputStream = new AssetFileDescriptor.AutoCloseInputStream(assetFileDescriptorA);
                    try {
                        byte[] bArr2 = new byte[autoCloseInputStream.available()];
                        autoCloseInputStream.read(bArr2);
                        byte[] bArrS2 = cqca.s(bArr2, 1048576);
                        autoCloseInputStream.close();
                        bArr = bArrS2;
                    } finally {
                    }
                } catch (IOException | NullPointerException | SecurityException e3) {
                    ekrw ekrwVarJ6 = a.j();
                    ekrwVarJ6.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ6).g(e3)).h("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider", "getCsApkLogFile", (char) 195, "LogFeedbackDataProvider.java")).q("Could not write CS APK log file");
                }
            }
        } catch (FileNotFoundException e4) {
            ekrw ekrwVarJ7 = a.j();
            ekrwVarJ7.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ7).g(e4)).h("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider", "getCsApkLogFile", (char) 182, "LogFeedbackDataProvider.java")).q("Could not open CS APK log file");
        }
        if (bArr != null && bArr.length > 0) {
            arrayList.add(new FileTeleporter(bArr, "CS APK log"));
        }
        cqnl cqnlVar = this.e;
        final int iIntValue = ((Integer) b.e()).intValue();
        ((eksl) cqnl.a.n().h("com/google/android/apps/messaging/shared/util/flogger/FloggerUtil", "getFloggerLogData", 52, "FloggerUtil.java")).q("Trying to get Flogger disk logs in feedback.");
        if (iIntValue <= 0) {
            throw new IllegalArgumentException("getFloggerLogData called with non-positive sizeLimit");
        }
        ehql ehqlVar = cqnlVar.b;
        return eiju.g(ehqlVar.a().f(eiid.e(new eopl() { // from class: ehqk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eopl
            public final eopy a(eopt eoptVar, Object obj) {
                return new eopy(eork.i(evqs.B((InputStream) obj).I()));
            }
        }), ehqlVar.a).g()).h(new ejvr() { // from class: cqnj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                byte[] bArr3 = (byte[]) obj;
                eksp ekspVar = cqnl.a;
                int length = bArr3.length;
                int i = iIntValue;
                if (length == 0) {
                    ((eksl) ((eksl) cqnl.a.j()).h("com/google/android/apps/messaging/shared/util/flogger/FloggerUtil", "getFloggerLogData", 60, "FloggerUtil.java")).q("No flogger disk logs found.");
                    return bArr3;
                }
                try {
                    byte[] bArrS3 = cqca.s(bArr3, i);
                    eksl ekslVar = (eksl) cqnl.a.h();
                    ekslVar.X(cqnh.a, Integer.valueOf(bArrS3.length));
                    ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/util/flogger/FloggerUtil", "getFloggerLogData", 70, "FloggerUtil.java")).q("Returning flogger disk logs.");
                    return bArrS3;
                } catch (IOException e5) {
                    ((eksl) ((eksl) ((eksl) cqnl.a.j()).g(e5)).h("com/google/android/apps/messaging/shared/util/flogger/FloggerUtil", "getFloggerLogData", 'I', "FloggerUtil.java")).q("Exception truncating flogger log data");
                    return new byte[0];
                }
            }
        }, cqnlVar.c).h(new ejvr() { // from class: cqbt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                byte[] bArr3 = (byte[]) obj;
                ekrg ekrgVar2 = cqbu.a;
                List list = arrayList;
                if (bArr3 != null) {
                    try {
                        if (bArr3.length > 0) {
                            list.add(new FileTeleporter(bArr3, "Messages Flogger log"));
                            return list;
                        }
                    } catch (IllegalArgumentException e5) {
                        ekrw ekrwVarJ8 = cqbu.a.j();
                        ekrwVarJ8.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ8).g(e5)).h("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider", "providePsbdData", 't', "LogFeedbackDataProvider.java")).q("Failed to include flogger bugle logs in user feedback");
                        return list;
                    }
                }
                ekrw ekrwVarH3 = cqbu.a.h();
                ekrwVarH3.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ekrwVarH3).h("com/google/android/apps/messaging/shared/util/common/LogFeedbackDataProvider", "providePsbdData", 113, "LogFeedbackDataProvider.java")).q("No bugle flogger logs attached to feedback.");
                return list;
            }
        }, this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final /* synthetic */ eiju d() {
        return cdfd.d();
    }
}
