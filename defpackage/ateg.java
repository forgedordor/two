package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ateg implements atnv {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ateg(fcsu fcsuVar) {
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    @Override // defpackage.atnv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final emxe a(atbq atbqVar) throws NumberFormatException {
        atbd atbdVar = (atbd) atbqVar;
        ekgp ekgpVar = atbdVar.c;
        long j = 0;
        if (ekgpVar.containsKey("Retry-After")) {
            List list = (List) ekgpVar.get("Retry-After");
            if (!list.isEmpty()) {
                try {
                    j = Long.parseLong((String) list.get(0));
                } catch (NumberFormatException e) {
                    ((eksl) ((eksl) ((eksl) atbq.f.j()).g(e)).h("com/google/android/apps/messaging/shared/chatapi/filetransfer/FileTransferFailure", "getRetryAfterValue", 146, "FileTransferFailure.java")).t("Failed to parse %s header. Retrying immediately.", "Retry-After");
                }
            }
        }
        int i = atbdVar.b;
        int i2 = 4;
        if (i != 401) {
            if (i == 410) {
                i2 = 2;
            } else if (i != 422) {
                if (i != 403) {
                    if (i != 404) {
                        i2 = 3;
                    }
                } else if (true != ((Boolean) this.a.b()).booleanValue()) {
                }
            }
        }
        emxb emxbVar = (emxb) emxe.a.createBuilder();
        emxbVar.copyOnWrite();
        emxe emxeVar = (emxe) emxbVar.instance;
        emxeVar.c = i2 - 1;
        emxeVar.b = 1 | emxeVar.b;
        emxbVar.copyOnWrite();
        emxe emxeVar2 = (emxe) emxbVar.instance;
        emxeVar2.b |= 2;
        emxeVar2.d = j;
        return (emxe) emxbVar.build();
    }
}
