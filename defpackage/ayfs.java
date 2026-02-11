package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
enum ayfs {
    NO_FILE_TRANSFER_BIND_DATA(true),
    UPLOAD_RESUME_SUCCESS(false),
    UPLOAD_RESUME_FAILED(true),
    DOWNLOAD_RESUME_SUCCESS(false),
    DOWNLOAD_RESUME_FAILED(true),
    DOWNLOAD_START_SUCCESS(false),
    DOWNLOAD_START_FAILED(true);

    public final boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ayfs(boolean z) {
        this.h = z;
    }
}
