package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.ims.filetransfer.http.PendingTransferInfo;
import com.google.android.ims.filetransfer.http.message.HttpFileTransferPushMessage;
import com.google.android.ims.rcsservice.filetransfer.FileTransferEvent;
import com.google.android.ims.rcsservice.filetransfer.FileTransferInfo;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dffb extends dffd {
    private final dewo f;
    private final dfdv g;
    private final boolean h;
    private final String i;
    private final long j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dffb(dfes dfesVar, Context context, dewo dewoVar, long j, long j2, String str, dfhn dfhnVar, dfdv dfdvVar, String str2, boolean z, dfez dfezVar) {
        super(context, dfhnVar, dfezVar, dfesVar, j, str2);
        this.f = dewoVar;
        this.g = dfdvVar;
        this.j = j2;
        this.i = str;
        this.h = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dffb d(dfes dfesVar, Context context, dewo dewoVar, long j, long j2, dfhn dfhnVar, dfdv dfdvVar, String str) {
        dfny dfnyVar = dfez.c;
        dfet dfetVar = new dfet();
        dfetVar.b(false);
        dfetVar.c(false);
        return new dffb(dfesVar, context, dewoVar, j, j2, null, dfhnVar, dfdvVar, str, true, dfetVar.d());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dffb e(dfes dfesVar, Context context, dewo dewoVar, long j, long j2, String str, dfhn dfhnVar, dfdv dfdvVar, String str2, boolean z) {
        dfny dfnyVar = dfez.c;
        dfet dfetVar = new dfet();
        dfetVar.b(false);
        dfetVar.c(z);
        return new dffb(dfesVar, context, dewoVar, j, j2, str, dfhnVar, dfdvVar, str2, false, dfetVar.d());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f() {
        this.g.c(new FileTransferEvent(20013, this.d, 8L, this.e), dhjl.SEND_PUSH_MESSAGE_LISTENER);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    @Override // defpackage.dffd, defpackage.dfif
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(byte[] bArr, Uri uri) throws XmlPullParserException, IllegalStateException, IllegalArgumentException {
        long j;
        byte[] bArrC;
        byte[] bArr2;
        super.b(bArr, uri);
        PendingTransferInfo pendingTransferInfoA = this.b.a(Long.toString(this.d));
        if (pendingTransferInfoA != null) {
            FileTransferInfo fileTransferInfo = pendingTransferInfoA.mFileTransferInfo;
            String str = fileTransferInfo.b;
            str.getClass();
            j = str.contains("audio") ? fileTransferInfo.g : 0L;
        }
        if (j > 0) {
            try {
                HttpFileTransferPushMessage httpFileTransferPushMessageA = HttpFileTransferPushMessage.a(bArr);
                httpFileTransferPushMessageA.mFileInfo.mAudioDuration = j;
                bArrC = httpFileTransferPushMessageA.c();
            } catch (IOException e) {
                dhja.q("Could not parse ft response data: %s", e.getMessage());
            }
            bArr2 = bArrC != null ? bArrC : bArr;
        }
        if (this.h) {
            if (this.f.d(this.j, this.e, "application/vnd.gsma.rcs-ft-http+xml", bArr2).succeeded()) {
                return;
            }
            f();
            return;
        }
        byte[] bArr3 = bArr2;
        String str2 = this.i;
        if (str2 == null) {
            dhja.g("Failed to send file transfer push message in a one on one conversation. The remote user ID is null.", new Object[0]);
            f();
        } else {
            if (this.f.f(str2, this.j, bArr3, "application/vnd.gsma.rcs-ft-http+xml", this.e).succeeded()) {
                return;
            }
            f();
        }
    }
}
