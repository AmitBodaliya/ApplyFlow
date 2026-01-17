import SwiftUI

@main
struct iOSApp: App {

//     Attach AppDelegate
    @UIApplicationDelegateAdaptor(AppDelegate.self) var appDelegate


    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }

}