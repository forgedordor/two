package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum elil implements evst {
    UNKNOWN_BUGLE_OPEN_CAUSE(0),
    VIA_LAUNCH_ICON(1),
    VIA_NOTIFICATION(2),
    VIA_SHARING_INTENT(3),
    VIA_LOCKSCREEN(4),
    VIA_WIDGET(5),
    VIA_OTHER_APPS_WITHOUT_SHARING_DATA(6),
    VIA_DEFAULT(7),
    VIA_SHORTCUT(8),
    VIA_TRAMPOLINE(9),
    VIA_ASSISTANT_APP_CONTROL(10);

    public final int l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    elil(int i) {
        this.l = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.l);
    }
}
