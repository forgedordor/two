package defpackage;

import android.app.PendingIntent;
import com.google.android.ims.rcsservice.filetransfer.FileDownloadRequest;
import com.google.android.rcs.client.messaging.data.FileInformation;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dhcg extends FileDownloadRequest {
    private final PendingIntent a;
    private final FileInformation b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhcg(PendingIntent pendingIntent, FileInformation fileInformation) {
        this.a = pendingIntent;
        this.b = fileInformation;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.ims.rcsservice.filetransfer.FileDownloadRequest
    public final PendingIntent a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.ims.rcsservice.filetransfer.FileDownloadRequest
    public final FileInformation b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FileDownloadRequest) {
            FileDownloadRequest fileDownloadRequest = (FileDownloadRequest) obj;
            if (this.a.equals(fileDownloadRequest.a()) && this.b.equals(fileDownloadRequest.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        FileInformation fileInformation = this.b;
        return "FileDownloadRequest{intent=" + this.a.toString() + ", fileInformation=" + fileInformation.toString() + "}";
    }
}
