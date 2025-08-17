package ch.qos.logback.core.joran.event;

import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import org.xml.sax.Locator;

/* loaded from: classes2.dex */
public class BodyEvent extends SaxEvent {
    private String text;

    BodyEvent(String str, Locator locator) {
        super(null, null, null, locator);
        this.text = str;
    }

    public void append(String str) {
        this.text += str;
    }

    public String getText() {
        String str = this.text;
        return str != null ? str.trim() : str;
    }

    public String toString() {
        return "BodyEvent(" + getText() + ")" + this.locator.getLineNumber() + LogWriteConstants.SPLIT + this.locator.getColumnNumber();
    }
}
