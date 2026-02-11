package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.android.vcard.VCardConfig;
import com.android.vcard.VCardEntryCounter;
import com.android.vcard.VCardInterpreter;
import com.android.vcard.VCardParser_V21;
import com.android.vcard.VCardParser_V30;
import com.android.vcard.VCardSourceDetector;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxfd implements bxgk {
    private static final cqce h = cqce.g("Bugle", "VCardRequest");
    private static final int i = (int) TimeUnit.SECONDS.toMillis(10);
    public final cpbn a;
    public final bxfo b;
    public final bxfn c;
    public final fcsu d;
    public final Context e;
    public final List f = new ArrayList();
    public bxfi g;
    private final fcsu j;
    private final bxgl k;
    private final Uri l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxfd(fcsu fcsuVar, cpbn cpbnVar, bxfo bxfoVar, bxfn bxfnVar, fcsu fcsuVar2, Context context, bxgl bxglVar, Uri uri) {
        this.j = fcsuVar;
        this.a = cpbnVar;
        this.b = bxfoVar;
        this.c = bxfnVar;
        this.d = fcsuVar2;
        this.e = context;
        this.k = bxglVar;
        this.l = uri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026 A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:4:0x0016, B:8:0x001f, B:9:0x0022, B:11:0x0026, B:12:0x0031, B:13:0x0035, B:21:0x0048, B:22:0x004f), top: B:43:0x0016, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean g(Uri uri, int i2, VCardInterpreter vCardInterpreter, boolean z) throws IOException, qyu {
        cqaz.h();
        ContentResolver contentResolver = this.e.getContentResolver();
        try {
            try {
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                VCardParser_V21 vCardParser_V21 = new VCardParser_V21(i2);
                vCardParser_V21.addInterpreter(vCardInterpreter);
                try {
                    try {
                        try {
                            try {
                                vCardParser_V21.parse(inputStreamOpenInputStream);
                                if (inputStreamOpenInputStream == null) {
                                    return true;
                                }
                            } catch (Throwable th) {
                                if (inputStreamOpenInputStream != null) {
                                    try {
                                        inputStreamOpenInputStream.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (qyw unused2) {
                            inputStreamOpenInputStream.close();
                            if (vCardInterpreter instanceof bxhd) {
                                bxhd bxhdVar = (bxhd) vCardInterpreter;
                                bxhdVar.b = null;
                                bxhdVar.a.clear();
                            }
                            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                            try {
                                VCardParser_V30 vCardParser_V30 = new VCardParser_V30(i2);
                                vCardParser_V30.addInterpreter(vCardInterpreter);
                                vCardParser_V30.parse(inputStreamOpenInputStream);
                                if (inputStreamOpenInputStream == null) {
                                    return true;
                                }
                                inputStreamOpenInputStream.close();
                                return true;
                            } catch (qyw e) {
                                throw new qyq("vCard with unsupported version.", e);
                            }
                        }
                    } catch (IOException unused3) {
                        if (vCardInterpreter instanceof bxhd) {
                        }
                        inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                        VCardParser_V30 vCardParser_V302 = new VCardParser_V30(i2);
                        vCardParser_V302.addInterpreter(vCardInterpreter);
                        vCardParser_V302.parse(inputStreamOpenInputStream);
                        if (inputStreamOpenInputStream == null) {
                        }
                        inputStreamOpenInputStream.close();
                        return true;
                    }
                    inputStreamOpenInputStream.close();
                    return true;
                } catch (IOException unused4) {
                    return true;
                }
            } catch (IOException e2) {
                h.o("IOException was emitted.", e2);
                return false;
            }
        } catch (qyv e3) {
            if ((e3 instanceof qyu) && z) {
                throw ((qyu) e3);
            }
            return false;
        } catch (qyq unused5) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final int a() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final int b() {
        return 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final bxgi c() {
        return ((bxgj) this.j.b()).c(4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final bxgl d() {
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final /* bridge */ /* synthetic */ bxgz e(List list) throws InterruptedException, qyq, IOException {
        boolean zG;
        cqaz.h();
        cqaz.i(this.g);
        cqaz.a(0, this.f.size());
        CountDownLatch countDownLatch = new CountDownLatch(1);
        cqaz.h();
        VCardInterpreter vCardEntryCounter = new VCardEntryCounter();
        VCardSourceDetector vCardSourceDetector = new VCardSourceDetector();
        Uri uri = this.l;
        try {
            try {
                zG = g(uri, 0, vCardSourceDetector, true);
            } catch (qyu unused) {
                zG = g(uri, vCardSourceDetector.getEstimatedType(), vCardEntryCounter, false);
            }
            if (zG) {
                cqaz.h();
                int estimatedType = vCardSourceDetector.getEstimatedType();
                if (estimatedType == 0) {
                    estimatedType = VCardConfig.getVCardTypeFromString("default");
                }
                bxhd bxhdVar = new bxhd(estimatedType);
                bxhdVar.c.add(new bxfc(this, countDownLatch));
                try {
                    if (g(uri, estimatedType, bxhdVar, false)) {
                        countDownLatch.await(i, TimeUnit.MILLISECONDS);
                        bxfi bxfiVar = this.g;
                        if (bxfiVar != null) {
                            return bxfiVar;
                        }
                        throw new qyq("Failure or timeout loading vcard");
                    }
                } catch (qyu e) {
                    h.o("Must not reach here.", e);
                }
            }
        } catch (qyu e2) {
            h.o("Must not reach here.", e2);
        }
        throw new qyq("Invalid vcard");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgk
    public final String f() {
        return this.l.toString();
    }
}
