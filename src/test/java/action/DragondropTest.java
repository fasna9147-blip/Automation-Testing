package action;

import org.testng.Assert;
import org.testng.annotations.Test;
;

public class DragondropTest extends DragondropBase {

    @Test
    public void verifyDragAndDrop() {
        DragondropPage dragDropPage = new DragondropPage(driver);
        dragDropPage.performDragAndDrop();
        Assert.assertEquals(dragDropPage.getDroppedText(), "Dropped!");
    }
}