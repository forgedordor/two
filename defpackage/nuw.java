package defpackage;

import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nuw implements nvl {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    @Override // defpackage.nvl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(mau mauVar) {
        String str = mauVar.o;
        if (str != null) {
            switch (str) {
                case "text/x-ssa":
                case "text/vtt":
                    return 1;
                case "application/x-mp4-vtt":
                    return 2;
                case "application/x-subrip":
                    return 1;
                case "application/x-quicktime-tx3g":
                case "application/pgs":
                case "application/vobsub":
                case "application/dvbsubs":
                    return 2;
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: ".concat(String.valueOf(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    @Override // defpackage.nvl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nvn b(mau mauVar) {
        String str = mauVar.o;
        if (str != null) {
            switch (str) {
                case "text/x-ssa":
                    return new nwq(mauVar.r);
                case "text/vtt":
                    return new nxs();
                case "application/x-mp4-vtt":
                    return new nxi();
                case "application/x-subrip":
                    return new nwu();
                case "application/x-quicktime-tx3g":
                    return new nxf(mauVar.r);
                case "application/pgs":
                    return new nwo();
                case "application/vobsub":
                    return new nxh(mauVar.r);
                case "application/dvbsubs":
                    return new nwm(mauVar.r);
                case "application/ttml+xml":
                    return new nxa();
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: ".concat(String.valueOf(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nvl
    public final boolean c(mau mauVar) {
        String str = mauVar.o;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }
}
