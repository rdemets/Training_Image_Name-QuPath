def server = getCurrentServer()
def manager = server.getManager()
def annotations = []
for (def region in manager.getRegions()) {
    def roi = ROIs.createRectangleROI(region)
    def server2 = manager.getServer(region, 1)
    def name = server2.getMetadata().getName()
    def pathObject = PathObjects.createAnnotationObject(roi)
    pathObject.setName(name)
    annotations << pathObject
}
addObjects(annotations)